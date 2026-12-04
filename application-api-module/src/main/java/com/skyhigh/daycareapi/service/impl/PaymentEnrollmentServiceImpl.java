package com.skyhigh.daycareapi.service.impl;

import com.skyhigh.daycareapi.billing.billingapimodule.model.ChildPaymentEnrollment;
import com.skyhigh.daycareapi.billing.billingapimodule.model.FeePlan;
import com.skyhigh.daycareapi.billing.billingapimodule.repository.FeePlanRepository;
import com.skyhigh.daycareapi.model.DayCareEnrollment;
import com.skyhigh.daycareapi.model.dto.DayCareEnrollmentDto;
import com.skyhigh.daycareapi.repository.ChildRepository;
import com.skyhigh.daycareapi.repository.DayCareEnrollmentRepository;
import com.skyhigh.daycareapi.repository.DaycareRepository;
import com.skyhigh.daycareapi.repository.PaymentEnrollmentRepository;
import com.skyhigh.daycareapi.service.EnrollmentService;
import com.skyhigh.daycareapi.service.PaymentEnrollmentService;
import com.skyhigh.daycareapi.util.convertor.ChildPaymentEnrollmentConvertor;
import com.skyhigh.domainmodule.model.Child;
import com.skyhigh.domainmodule.model.DaycareConfig;
import com.skyhigh.domainmodule.model.constants.EnrollmentStatus;
import com.skyhigh.domainmodule.model.dto.ChildPaymentEnrollmentsDto;
import com.skyhigh.domainmodule.model.facility.DayCare;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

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

    @Autowired
    private EnrollmentService enrollmentService;

    @Autowired
    private DayCareEnrollmentRepository dayCareEnrollmentRepository;

    @Override
    public ChildPaymentEnrollmentsDto createChildPaymentEnrollment(ChildPaymentEnrollmentsDto childPaymentEnrollmentsDto) {
        Child child = childRepository.findById(childPaymentEnrollmentsDto.getChildId())
                .orElseThrow(() -> new RuntimeException("Child not found with id: " + childPaymentEnrollmentsDto.getChildId()));
        DayCare dayCare = daycareRepository.findById(childPaymentEnrollmentsDto.getDaycareId())
                .orElseThrow(() -> new RuntimeException("Daycare not found with id: " + childPaymentEnrollmentsDto.getDaycareId()));
        FeePlan feePlan = feePlanRepository.findById(childPaymentEnrollmentsDto.getFeePlanId())
                .orElseThrow(() -> new RuntimeException("Fee plan not found with id: " + childPaymentEnrollmentsDto.getFeePlanId()));
        ChildPaymentEnrollment childPaymentEnrollment = childPaymentEnrollmentConvertor.toEntity(childPaymentEnrollmentsDto, child, dayCare, feePlan);

        DayCareEnrollment enrollment = enrollmentService.getEnrolmentByChildAndDaycare(child, dayCare);
        enrollment.setPaymentEnabled(true);
        dayCareEnrollmentRepository.save(enrollment);

        ChildPaymentEnrollmentsDto res = childPaymentEnrollmentConvertor.convert(paymentEnrollmentRepository.save(childPaymentEnrollment));

        return res;
    }

    @Override
    public List<ChildPaymentEnrollmentsDto> getPaymentEnrolments(Long childId, Long daycareId, Long feePlanId, EnrollmentStatus status) {
        return List.of();
    }
}
