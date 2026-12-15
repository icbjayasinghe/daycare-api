package com.skyhigh.daycareapi.controller.impl;




import com.skyhigh.daycareapi.controller.NotificationsApi;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.context.request.NativeWebRequest;

import java.util.Optional;
import jakarta.annotation.Generated;

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-12-15T17:53:53.431940-04:00[America/Halifax]", comments = "Generator version: 7.12.0")
@Controller
@RequestMapping("${openapi.swaggerDaycare.base-path:/skyhigh-00b/DaycareAPI/1.0.0}")
public class NotificationsApiController implements NotificationsApi {

    private final NativeWebRequest request;

    @Autowired
    public NotificationsApiController(NativeWebRequest request) {
        this.request = request;
    }

    @Override
    public Optional<NativeWebRequest> getRequest() {
        return Optional.ofNullable(request);
    }

}
