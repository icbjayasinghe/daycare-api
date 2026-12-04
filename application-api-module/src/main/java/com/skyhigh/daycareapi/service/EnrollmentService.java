package com.skyhigh.daycareapi.service;

import com.skyhigh.daycareapi.model.DayCareEnrollment;
import com.skyhigh.domainmodule.model.Child;
import com.skyhigh.domainmodule.model.constants.EnrollmentStatus;
import com.skyhigh.daycareapi.model.dto.DayCareEnrollmentDto;
import com.skyhigh.domainmodule.model.facility.DayCare;

import java.util.List;

public interface EnrollmentService {
    List<DayCareEnrollmentDto> getEnrollmentList(String loggedInParentEmail, String loggedInDayCareEmail, EnrollmentStatus status);

    DayCareEnrollmentDto updateEnrollment(DayCareEnrollmentDto dayCareEnrollmentDto);

    DayCareEnrollment getEnrolmentByChildAndDaycare(Child child, DayCare dayCare);
}
