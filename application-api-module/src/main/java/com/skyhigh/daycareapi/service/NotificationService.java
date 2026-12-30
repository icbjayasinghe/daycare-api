package com.skyhigh.daycareapi.service;

import com.skyhigh.domainmodule.model.constants.NotificationType;
import com.skyhigh.domainmodule.model.constants.RecipientType;
import com.skyhigh.domainmodule.model.dto.NotificationDto;
import org.openapitools.jackson.nullable.JsonNullable;

import java.util.List;

public interface NotificationService {
    void createNotification(Long recipientId, RecipientType recipientType, String title, String message, NotificationType notificationType, JsonNullable<String> referenceType, JsonNullable<Long> referenceId);

//    List<Notification> getNotifications(Long recipientId, int size);

    List<NotificationDto> getNotifications(Long recipientId, RecipientType recipientType, Integer size);

    NotificationDto markNotificationAsRead(Long notificationId);
}
