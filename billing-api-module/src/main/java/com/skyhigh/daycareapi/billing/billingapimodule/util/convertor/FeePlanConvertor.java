package com.skyhigh.daycareapi.billing.billingapimodule.util.convertor;

import com.skyhigh.daycareapi.billing.billingapimodule.model.FeePlan;
import com.skyhigh.daycareapi.billing.billingapimodule.model.dto.FeePlanDto;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Service;

@Service
public class FeePlanConvertor implements Converter<FeePlan, FeePlanDto>{
    @Override
    public FeePlanDto convert(FeePlan source) {
        FeePlanDto feePlanDto = new FeePlanDto();
        feePlanDto.setId(source.getId());
        feePlanDto.setName(source.getName());
        feePlanDto.setDescription(source.getDescription());
        feePlanDto.setAmount(source.getAmount());
        feePlanDto.setHoursPerDay(source.getHoursPerDay());
        feePlanDto.setActive(source.getActive());
        feePlanDto.setCreatedAt(source.getCreatedAt());
        feePlanDto.setEffectiveFrom(source.getEffectiveFrom());
        feePlanDto.setEffectiveTo(source.getEffectiveTo());
        feePlanDto.setFeePlanType(source.getFeePlanType());
        return feePlanDto;
    }

    public FeePlan toEntity(FeePlanDto dto) {
        FeePlan feePlan = new FeePlan();
        feePlan.setId(dto.getId());
        feePlan.setDaycareId(dto.getDaycareId());
        feePlan.setName(dto.getName());
        feePlan.setDescription(dto.getDescription());
        feePlan.setAmount(dto.getAmount());
        feePlan.setHoursPerDay(dto.getHoursPerDay());
        feePlan.setActive(dto.getActive());
        feePlan.setCreatedAt(dto.getCreatedAt());
        feePlan.setEffectiveFrom(dto.getEffectiveFrom());
        feePlan.setEffectiveTo(dto.getEffectiveTo());
        feePlan.setFeePlanType(dto.getFeePlanType());
        return feePlan;
    }

}