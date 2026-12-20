package com.skyhigh.daycareapi.util.convertor;

import com.skyhigh.daycareapi.model.DayCareEnrollment;
import com.skyhigh.daycareapi.model.dto.ChildDto;
import com.skyhigh.daycareapi.model.dto.DayCareDto;
import com.skyhigh.daycareapi.model.dto.DayCareEnrollmentDto;
import com.skyhigh.domainmodule.model.Address;
import com.skyhigh.domainmodule.model.Notification;
import com.skyhigh.domainmodule.model.dto.NotificationDto;
import com.skyhigh.domainmodule.model.facility.Owner;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Service;

@Service
public class NotificationConvertor implements Converter<Notification, NotificationDto> {

    @Override
    public NotificationDto convert(Notification notification) {
        return NotificationDto.builder()
                .id(notification.getId())
                .recipientId(notification.getRecipientId())
                .recipientType(notification.getRecipientType())
                .title(notification.getTitle())
                .notificationType(notification.getNotificationType())
                .referenceType(notification.getReferenceType())
                .referenceId(notification.getReferenceId())
                .readAt(notification.getReadAt())
                .updatedAt(notification.getUpdatedAt())
                .message(notification.getMessage())
                .isRead(notification.getIsRead())
                .createdAt(notification.getCreatedAt())
                .build();
    }


}
