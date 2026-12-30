package com.skyhigh.daycareapi.service.impl;

import com.skyhigh.daycareapi.repository.NotificationRepository;
import com.skyhigh.daycareapi.service.NotificationService;
import com.skyhigh.daycareapi.util.convertor.NotificationConvertor;
import com.skyhigh.domainmodule.model.Notification;
import com.skyhigh.domainmodule.model.constants.NotificationType;
import com.skyhigh.domainmodule.model.constants.RecipientType;
import com.skyhigh.domainmodule.model.dto.NotificationDto;
import org.aspectj.bridge.MessageHandler;
import org.openapitools.jackson.nullable.JsonNullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.data.domain.PageRequest;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;
import java.util.List;

@Service
public class NotificationServiceImpl implements NotificationService {

    @Autowired
    private NotificationRepository notificationRepository;

    @Autowired
    private NotificationConvertor notificationConvertor;

    @Autowired
    private ApplicationEventPublisher events;


    @Override
    @Transactional
    public void createNotification(Long recipientId, RecipientType recipientType, String title, String message, NotificationType notificationType, JsonNullable<String> referenceType, JsonNullable<Long> referenceId) {
        Notification notification = new Notification();
        notification.setRecipientId(recipientId);
        notification.setRecipientType(recipientType);
        notification.setTitle(title);
        notification.setMessage(message);
        notification.setNotificationType(notificationType);
        notification.setReferenceType(referenceType);
        notification.setReferenceId(referenceId);
        notification.setCreatedAt(OffsetDateTime.now());
        notification.setUpdatedAt(OffsetDateTime.now());
        notification.setIsRead(false);

        Notification res = notificationRepository.save(notification);

        NotificationDto notificationDto = notificationConvertor.convert(res);

        events.publishEvent(notificationDto);
//        messagingTemplate.convertAndSend("/topic/notifications", notificationDto);
//        messageHandler.notify(notificationDto);
    }

//    @Override
//    public List<Notification> getNotifications(Long recipientId, int size) {
//        Limit limit = new Limit(0,size);
//        List<Notification> notifications = notificationRepository.findByRecipientIdOrderByCreatedAtDesc(recipientId, limit);
//        return notifications;
//    }

    @Override
    public List<NotificationDto> getNotifications(Long recipientId, RecipientType recipientType, Integer size) {
//        if(page == null || size == null){
//            page = 1;
//        }
        List<Notification> notifications = notificationRepository.findByRecipientIdOrderByCreatedAtDesc(recipientId, PageRequest.of(0, size));
        List<NotificationDto> notificationDtos = notifications.stream().map(notification -> notificationConvertor.convert(notification)).toList();
        return notificationDtos;
    }

    @Override
    public NotificationDto markNotificationAsRead(Long notificationId) {
        Notification notification = notificationRepository.findById(notificationId).orElseThrow(
                ()-> new RuntimeException("Notification not found with id: " + notificationId)
        );
        notification.setIsRead(true);
        notification.setUpdatedAt(OffsetDateTime.now());
        Notification res = notificationRepository.save(notification);
        return notificationConvertor.convert(res);
    }
}
