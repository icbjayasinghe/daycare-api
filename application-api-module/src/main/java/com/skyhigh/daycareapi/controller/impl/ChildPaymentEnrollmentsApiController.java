package com.skyhigh.daycareapi.controller.impl;

import com.skyhigh.daycareapi.controller.ChildPaymentEnrollmentsApi;

import com.skyhigh.daycareapi.service.PaymentEnrollmentService;
import com.skyhigh.domainmodule.model.constants.EnrollmentStatus;
import com.skyhigh.domainmodule.model.dto.ChildPaymentEnrollmentsDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.context.request.NativeWebRequest;

import java.util.List;
import java.util.Optional;
import jakarta.annotation.Generated;

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-11-30T11:15:18.145504-04:00[America/Halifax]")
@Controller
@RequestMapping("${openapi.swaggerDaycare.base-path:/api}")
public class ChildPaymentEnrollmentsApiController implements ChildPaymentEnrollmentsApi {

    private final NativeWebRequest request;

    @Autowired
    public ChildPaymentEnrollmentsApiController(NativeWebRequest request) {
        this.request = request;
    }

    @Autowired
    PaymentEnrollmentService paymentEnrollmentService;

    @Override
    public Optional<NativeWebRequest> getRequest() {
        return Optional.ofNullable(request);
    }

    @Override
    public ResponseEntity<ChildPaymentEnrollmentsDto> createChildPaymentEnrollment(ChildPaymentEnrollmentsDto childPaymentEnrollmentsDto) {
        ChildPaymentEnrollmentsDto childPaymentEnrollmentsDtoRes = paymentEnrollmentService.createChildPaymentEnrollment(childPaymentEnrollmentsDto);
        return ResponseEntity.ok(childPaymentEnrollmentsDtoRes);
    }

    @Override
    public ResponseEntity<List<ChildPaymentEnrollmentsDto>> getAllChildPaymentEnrollments(Long childId, Long daycareId, Long feePlanId, EnrollmentStatus status) {
        List<ChildPaymentEnrollmentsDto> paymentEnrollmentsDtoList = paymentEnrollmentService.getPaymentEnrolments(childId, daycareId, feePlanId, status);
        return ResponseEntity.ok(paymentEnrollmentsDtoList);
    }
}
