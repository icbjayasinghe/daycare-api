package com.skyhigh.daycareapi.service;

import com.skyhigh.domainmodule.model.dto.ChildPaymentEnrollmentsDto;

public interface PaymentEnrollmentService {
    ChildPaymentEnrollmentsDto createChildPaymentEnrollment(ChildPaymentEnrollmentsDto childPaymentEnrollmentsDto);
}
