package com.skyhigh.daycareapi.service.impl;

import com.skyhigh.daycareapi.model.DayCareEnrollment;
import com.skyhigh.daycareapi.model.dto.ChildDto;
import com.skyhigh.daycareapi.model.dto.DayCareDto;
import com.skyhigh.daycareapi.repository.DayCareApplicationRepository;
import com.skyhigh.domainmodule.model.Child;
import com.skyhigh.domainmodule.model.DayCareApplication;
import com.skyhigh.domainmodule.model.constants.ApplicationStatus;
import com.skyhigh.domainmodule.model.constants.EnrollmentStatus;
import com.skyhigh.daycareapi.model.dto.DayCareEnrollmentDto;
import com.skyhigh.daycareapi.repository.DayCareEnrollmentRepository;
import com.skyhigh.daycareapi.service.EnrollmentService;
import com.skyhigh.daycareapi.util.convertor.EnrollmentConvertor;
import com.skyhigh.domainmodule.model.facility.DayCare;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EnrollmentServiceImpl implements EnrollmentService {

    @Autowired
    private DayCareEnrollmentRepository enrollmentRepository;

    @Autowired
    private DayCareApplicationRepository applicationRepository;

    @Autowired
    EnrollmentConvertor enrollmentConvertor;

    @Override
    public List<DayCareEnrollmentDto> getEnrollmentList(String parentEmail, String dayCareEmail, EnrollmentStatus status) {

        List<DayCareEnrollment> enrollments = List.of();

        if (parentEmail != null && !parentEmail.isEmpty()) {
            if (status == null) {
                enrollments = enrollmentRepository.findDayCareEnrollmentByParentEmail(parentEmail);
            } else {
                enrollments = enrollmentRepository.findDayCareEnrollmentByParentEmailAndStatus(parentEmail, status);
            }
        }
        if (dayCareEmail != null && !dayCareEmail.isEmpty()) {
            if (status == null) {
                enrollments = enrollmentRepository.findDayCareEnrollmentByDaycareEmail(dayCareEmail);

            } else {
                enrollments = enrollmentRepository.findDayCareEnrollmentByDaycareEmailAndStatus(dayCareEmail, status);
            }
        }
        List<DayCareEnrollmentDto> response = enrollments.stream().map(enrollment -> {

            return enrollmentConvertor.convert(enrollment); // Replace with actual conversion logic
        }).toList();

        return response;
    }

    @Override
    public DayCareEnrollmentDto updateEnrollment(DayCareEnrollmentDto dayCareEnrollmentDto) {
        DayCareEnrollment enrollment = enrollmentRepository.findById(dayCareEnrollmentDto.getId())
                .orElseThrow(() -> new RuntimeException("Enrollment not found with id: " + dayCareEnrollmentDto.getId()));
        if (dayCareEnrollmentDto.getStatus() != null) {
            enrollment.setStatus(dayCareEnrollmentDto.getStatus());
        }
        DayCareDto daycare =  dayCareEnrollmentDto.getDaycare();
        ChildDto child = dayCareEnrollmentDto.getChild();

        if (dayCareEnrollmentDto.getStatus() == EnrollmentStatus.COMPLETED) {
            DayCareApplication application = applicationRepository
                    .findApplicationByDaycareAndChild(daycare.getId(), child.getId(), ApplicationStatus.ACCEPTED);
            application.setStatus(ApplicationStatus.ENROLLED);
            applicationRepository.save(application);
        }

        return enrollmentConvertor.convert(enrollmentRepository.save(enrollment));
    }

    @Override
    public DayCareEnrollment getEnrolmentByChildAndDaycare(Child child, DayCare dayCare) {
        return enrollmentRepository.findByChildAndDayCare(child, dayCare);
    }
}


