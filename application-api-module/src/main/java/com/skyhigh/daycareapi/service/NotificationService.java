package com.skyhigh.daycareapi.service;

import com.skyhigh.domainmodule.model.Notification;
import com.skyhigh.domainmodule.model.constants.NotificationType;
import com.skyhigh.domainmodule.model.constants.RecipientType;
import com.skyhigh.domainmodule.model.dto.NotificationDto;

import java.util.List;

public interface NotificationService {
    void createNotification(Long recipientId, RecipientType recipientType, String title, String message, NotificationType notificationType, String referenceType, Long referenceId);

//    List<Notification> getNotifications(Long recipientId, int size);

    List<NotificationDto> getNotifications(Long recipientId, RecipientType recipientType, Integer size);
}
