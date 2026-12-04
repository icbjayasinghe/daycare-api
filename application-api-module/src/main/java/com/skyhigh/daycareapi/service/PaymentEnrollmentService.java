package com.skyhigh.daycareapi.service;

import com.skyhigh.domainmodule.model.constants.EnrollmentStatus;
import com.skyhigh.domainmodule.model.dto.ChildPaymentEnrollmentsDto;

import java.util.List;

public interface PaymentEnrollmentService {
    ChildPaymentEnrollmentsDto createChildPaymentEnrollment(ChildPaymentEnrollmentsDto childPaymentEnrollmentsDto);

    List<ChildPaymentEnrollmentsDto> getPaymentEnrolments(Long childId, Long daycareId, Long feePlanId, EnrollmentStatus status);
}
