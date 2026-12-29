package com.skyhigh.daycareapi.messaging;

import com.skyhigh.daycareapi.repository.DaycareRepository;
import com.skyhigh.daycareapi.repository.ParentRepository;
import com.skyhigh.domainmodule.model.dto.NotificationDto;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.event.TransactionalEventListener;

import java.util.List;

import static com.skyhigh.domainmodule.model.constants.RecipientType.DAYCARE;
import static com.skyhigh.domainmodule.model.constants.RecipientType.PARENT;

@Component
public class NotificationPusher {

    @Autowired
    private SimpMessagingTemplate messagingTemplate;
    @Autowired
    private ParentRepository parentRepository;
    @Autowired
    private DaycareRepository dayCareRepository;

    @Transactional(propagation = Propagation.REQUIRES_NEW, readOnly = true)
    @TransactionalEventListener
    public void push(NotificationDto dto) {
        List<String> emails = switch (dto.getRecipientType()) {
            case PARENT -> parentRepository.findById(dto.getRecipientId())
                    .map(p -> List.of(p.getEmail())).orElse(List.of());
            case DAYCARE -> dayCareRepository.findById(dto.getRecipientId())
                    .map(d -> List.of(d.getOwner().getEmail())).orElse(List.of());
            default -> List.of();
        };
        emails.forEach(email -> messagingTemplate.convertAndSendToUser(
                email, "/queue/notifications", dto));
    }

}
