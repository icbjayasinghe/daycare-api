package com.skyhigh.daycareapi.controller.impl;




import com.skyhigh.daycareapi.controller.NotificationsApi;
import com.skyhigh.daycareapi.service.NotificationService;
import com.skyhigh.domainmodule.model.constants.RecipientType;
import com.skyhigh.domainmodule.model.dto.NotificationDto;
import com.skyhigh.domainmodule.model.dto.NotificationPageDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.context.request.NativeWebRequest;

import java.util.List;
import java.util.Optional;
import jakarta.annotation.Generated;

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-12-15T17:53:53.431940-04:00[America/Halifax]", comments = "Generator version: 7.12.0")
@Controller
@RequestMapping("${openapi.swaggerDaycare.base-path:/api}")
public class NotificationsApiController implements NotificationsApi {

    private final NativeWebRequest request;

    @Autowired
    NotificationService notificationService;

    @Autowired
    public NotificationsApiController(NativeWebRequest request) {
        this.request = request;
    }

    @Override
    public Optional<NativeWebRequest> getRequest() {
        return Optional.ofNullable(request);
    }



//    @Override
//    public ResponseEntity<NotificationPageDto> getNotifications(Long recipientId, RecipientType recipientType, Boolean unreadOnly, Integer page, Integer size, String sort) {
//        notificationService.getNotifications(recipientId, recipientType, unreadOnly, page, size, sort);
//        return NotificationsApi.super.getNotifications(recipientId, recipientType, unreadOnly, page, size, sort);
//    }


    @Override
    public ResponseEntity<List<NotificationDto>> getNotifications(Long recipientId, RecipientType recipientType, Integer size) {
        List<NotificationDto> notificationDtos = notificationService.getNotifications(recipientId, recipientType, size);;
        return ResponseEntity.ok(notificationDtos);
    }

    @Override
    public ResponseEntity<NotificationDto> markNotificationAsRead(Long notificationId) {
        NotificationDto notificationDto = notificationService.markNotificationAsRead(notificationId);
        return ResponseEntity.ok(notificationDto);
    }
}
