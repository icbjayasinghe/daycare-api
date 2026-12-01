package com.skyhigh.daycareapi.util.convertor;

import com.skyhigh.daycareapi.billing.billingapimodule.model.FeePlan;
import com.skyhigh.domainmodule.model.Child;
import com.skyhigh.domainmodule.model.facility.DayCare;
import org.springframework.core.convert.converter.Converter;
import com.skyhigh.daycareapi.billing.billingapimodule.model.ChildPaymentEnrollment;
import com.skyhigh.domainmodule.model.dto.ChildPaymentEnrollmentsDto;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Service
public class ChildPaymentEnrollmentConvertor implements Converter<ChildPaymentEnrollment, ChildPaymentEnrollmentsDto> {

    @Override
    public ChildPaymentEnrollmentsDto convert(ChildPaymentEnrollment source) {
        ChildPaymentEnrollmentsDto childPaymentEnrollmentsDto = ChildPaymentEnrollmentsDto.builder()
                .id(source.getId())
                .childId(source.getChild().getId())
                .feePlanId(source.getFeePlan().getId())
                .enrollmentDate(source.getEnrollmentDate())
                .notes(source.getNotes())
                .createdAt(LocalDate.from(source.getCreatedAt()))
                .enrollmentDate(source.getEnrollmentDate())
                .daycareId(source.getDayCare().getId())
                .status(source.getStatus())
                .updatedAt(LocalDate.from(source.getUpdatedAt()))
                .withdrawalDate(source.getWithdrawalDate())
                .build();
        return childPaymentEnrollmentsDto;

    }

    public ChildPaymentEnrollment toEntity(ChildPaymentEnrollmentsDto childPaymentEnrollmentsDto, Child child, DayCare dayCare, FeePlan feePlan) {
        ChildPaymentEnrollment childPaymentEnrollment = ChildPaymentEnrollment.builder()
                .child(child)
                .dayCare(dayCare)
                .feePlan(feePlan)
                .notes(String.valueOf(childPaymentEnrollmentsDto.getNotes()))
                .status(childPaymentEnrollmentsDto.getStatus())
                .withdrawalDate(childPaymentEnrollmentsDto.getWithdrawalDate())
                .updatedAt(LocalDateTime.now())
                .createdAt(LocalDateTime.now())
                .enrollmentDate(childPaymentEnrollmentsDto.getEnrollmentDate())
                .build();
        return childPaymentEnrollment;
    }


}
