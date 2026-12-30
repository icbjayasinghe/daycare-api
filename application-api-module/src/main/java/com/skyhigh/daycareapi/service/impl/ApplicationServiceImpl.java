package com.skyhigh.daycareapi.service.impl;

import com.skyhigh.daycareapi.service.NotificationService;
import com.skyhigh.domainmodule.model.DayCareApplication;
import com.skyhigh.daycareapi.model.DayCareEnrollment;
import com.skyhigh.domainmodule.model.constants.ApplicationStatus;
import com.skyhigh.domainmodule.model.constants.EnrollmentStatus;
import com.skyhigh.daycareapi.model.dto.DayCareApplicationDto;
import com.skyhigh.daycareapi.repository.ChildRepository;
import com.skyhigh.daycareapi.repository.DayCareApplicationRepository;
import com.skyhigh.daycareapi.repository.DayCareEnrollmentRepository;
import com.skyhigh.daycareapi.service.ApplicationService;
import com.skyhigh.daycareapi.util.convertor.DayCareApplicationConvertor;
import com.skyhigh.domainmodule.model.constants.NotificationType;
import com.skyhigh.domainmodule.model.constants.RecipientType;
import org.openapitools.jackson.nullable.JsonNullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ApplicationServiceImpl implements ApplicationService {

    @Autowired
    DayCareApplicationRepository applicationRepository;

    @Autowired
    DayCareEnrollmentRepository enrollmentRepository;

    @Autowired
    ChildRepository childRepository;

    @Autowired
    DayCareApplicationConvertor applicationConvertor;

    @Autowired
    NotificationService notificationService;

    @Override
    public List<DayCareApplicationDto> getApplications(String parentEmail, String dayCareEmail, ApplicationStatus status) {
        if (parentEmail != null && !parentEmail.isEmpty()) {
            if (status != null) {
                List<DayCareApplicationDto> applications = applicationRepository.findAllByParentEmailAndStatus(parentEmail, status)
                        .stream()
                        .map(application -> {
                            DayCareApplicationDto dto = applicationConvertor.convert(application);
                            return dto;
                        })
                        .toList();
                return applications;
            }
            List<DayCareApplicationDto> applications = applicationRepository.findAllByParentEmail(parentEmail)
                    .stream()
                    .map(application -> {
                        DayCareApplicationDto dto = applicationConvertor.convert(application);
                        return dto;
                    })
                    .toList();
            return applications;
        } else if (dayCareEmail != null && !dayCareEmail.isEmpty()) {
            if(status != null) {
                List<DayCareApplicationDto> applications = applicationRepository.findAllByDaycareEmailAndStatus(dayCareEmail, status)
                        .stream()
                        .map(application -> {
                            DayCareApplicationDto dto = applicationConvertor.convert(application);
                            return dto;
                        })
                        .toList();
                return applications;
            }
            List<DayCareApplicationDto> applications = applicationRepository.findAllByDayCareEmail(dayCareEmail)
                    .stream()
                    .map(application -> {
                        DayCareApplicationDto dto = applicationConvertor.convert(application);
                        return dto;
                    })
                    .toList();
            return applications;
        }
        return List.of();
    }

    @Override
    public DayCareApplicationDto updateApplication(DayCareApplicationDto newApplicationDto) {
        DayCareApplication application = applicationRepository.findById(newApplicationDto.getId())
                .orElseThrow(()-> new RuntimeException("Application not found with id: " + newApplicationDto.getId()));
        if (newApplicationDto.getStatus() == ApplicationStatus.ACCEPTED){
            DayCareEnrollment enrollment = DayCareEnrollment.builder()
                    .child(application.getChild())
                    .dayCare(application.getDayCare())
//                    .endDate()
//                    .enrollmentDate(java.time.LocalDate.now())
//                    .schedule()
                    .status(EnrollmentStatus.ACTIVE)
                    .paymentEnabled(false)
                    .build();
            enrollmentRepository.save(enrollment);

            Long recipientId = enrollment.getChild().getParent().getId();
            RecipientType recipientType = RecipientType.PARENT;
            String title = "Congratulations! Your application has been accepted.";
            String message = "Your application for "+enrollment.getDayCare().getName()+" has been accepted. You have to accept this application for the enrollment.";
//            String message = "A new  application has been submitted.";
            NotificationType notificationType = NotificationType.APPLICATION;
            String referenceType = "DayCareApplication";
            JsonNullable<Long> referenceId = JsonNullable.of(application.getId());
            notificationService.createNotification(recipientId, recipientType, title, message, notificationType, JsonNullable.of(referenceType), referenceId);

        }
        if (newApplicationDto.getStatus() == ApplicationStatus.ENROLLED) {
            DayCareEnrollment enrollment = enrollmentRepository.findByChildAndDayCare(application.getChild(), application.getDayCare());
            enrollment.setStatus(EnrollmentStatus.COMPLETED);
            enrollmentRepository.save(enrollment);
        }
        application.setStatus(newApplicationDto.getStatus());
        DayCareApplication   res = applicationRepository.save(application);

        return applicationConvertor.convert(res);
    }
}
