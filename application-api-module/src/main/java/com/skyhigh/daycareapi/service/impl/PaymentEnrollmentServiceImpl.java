package com.skyhigh.daycareapi.service.impl;

import com.skyhigh.daycareapi.billing.billingapimodule.model.ChildPaymentEnrollment;
import com.skyhigh.daycareapi.billing.billingapimodule.model.FeePlan;
import com.skyhigh.daycareapi.billing.billingapimodule.repository.FeePlanRepository;
import com.skyhigh.daycareapi.repository.ChildRepository;
import com.skyhigh.daycareapi.repository.DaycareRepository;
import com.skyhigh.daycareapi.repository.PaymentEnrollmentRepository;
import com.skyhigh.daycareapi.service.PaymentEnrollmentService;
import com.skyhigh.daycareapi.util.convertor.ChildPaymentEnrollmentConvertor;
import com.skyhigh.domainmodule.model.Child;
import com.skyhigh.domainmodule.model.DaycareConfig;
import com.skyhigh.domainmodule.model.dto.ChildPaymentEnrollmentsDto;
import com.skyhigh.domainmodule.model.facility.DayCare;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class PaymentEnrollmentServiceImpl implements PaymentEnrollmentService{

    @Autowired
    private PaymentEnrollmentRepository paymentEnrollmentRepository;

    @Autowired
    private ChildRepository childRepository;

    @Autowired
    private DaycareRepository daycareRepository;

    @Autowired
    private FeePlanRepository feePlanRepository;

    @Autowired
    private ChildPaymentEnrollmentConvertor childPaymentEnrollmentConvertor;

    @Override
    public ChildPaymentEnrollmentsDto createChildPaymentEnrollment(ChildPaymentEnrollmentsDto childPaymentEnrollmentsDto) {
        Child child = childRepository.findById(childPaymentEnrollmentsDto.getChildId())
                .orElseThrow(() -> new RuntimeException("Child not found with id: " + childPaymentEnrollmentsDto.getChildId()));
        DayCare dayCare = daycareRepository.findById(childPaymentEnrollmentsDto.getDaycareId())
                .orElseThrow(() -> new RuntimeException("Daycare not found with id: " + childPaymentEnrollmentsDto.getDaycareId()));
        FeePlan feePlan = feePlanRepository.findById(childPaymentEnrollmentsDto.getFeePlanId())
                .orElseThrow(() -> new RuntimeException("Fee plan not found with id: " + childPaymentEnrollmentsDto.getFeePlanId()));
        ChildPaymentEnrollment childPaymentEnrollment = childPaymentEnrollmentConvertor.toEntity(childPaymentEnrollmentsDto, child, dayCare, feePlan);

        ChildPaymentEnrollmentsDto res = childPaymentEnrollmentConvertor.convert(paymentEnrollmentRepository.save(childPaymentEnrollment));

        return res;
    }
}
