package com.skyhigh.daycareapi.service.impl;

import com.skyhigh.daycareapi.service.NotificationService;
import com.skyhigh.domainmodule.model.*;
import com.skyhigh.domainmodule.model.constants.*;
import com.skyhigh.daycareapi.model.constants.Role;
import com.skyhigh.daycareapi.model.dto.*;
import com.skyhigh.domainmodule.model.facility.DayCare;
import com.skyhigh.domainmodule.model.facility.Owner;
import com.skyhigh.daycareapi.repository.*;
import com.skyhigh.daycareapi.service.ApplicationService;
import com.skyhigh.daycareapi.service.DaycareService;
import com.skyhigh.daycareapi.service.KeycloakUserService;
import com.skyhigh.daycareapi.util.convertor.*;
import org.openapitools.jackson.nullable.JsonNullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.lang.Nullable;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import javax.validation.Valid;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class DaycareServiceImpl implements DaycareService {
    @Autowired
    DaycareRepository daycareRepository;

    @Autowired
    DaycareConvertor daycareConvertor;

    @Autowired
    AddressRepository  addressRepository;

    @Autowired
    OwnerRepository ownerRepository;

    @Autowired
    ChildRepository childRepository;

    @Autowired
    DayCareApplicationRepository dayCareApplicationRepository;

    @Autowired
    DaycareConfigRepository daycareConfigRepository;

    @Autowired
    DayCareEnrollmentRepository dayCareEnrollmentRepository;

    @Autowired
    AddressToAddressDto  addressToAddressDto;

    @Autowired
    OwnerConvertor ownerConvertor;

    @Autowired
    KeycloakUserService keycloakUserService;

    @Autowired
    ApplicationService applicationService;

    @Autowired
    NotificationService notificationService;

    @Autowired
    private DayCareApplicationConvertor dayCareApplicationConvertor;

    @Override
    public DayCareDto createDayCare(DayCareDto dayCareDto) {
        Address address = addressToAddressDto.toEntity(dayCareDto.getAddress());
        address = addressRepository.save(address);

        Owner owner = ownerConvertor.toEntity(dayCareDto.getOwners().getFirst());
        String keycloakUserId = keycloakUserService.createUser(owner, Role.PROVIDER);
        owner.setKeycloakUserId(keycloakUserId);
        owner = ownerRepository.save(owner);

        DayCare dayCare = daycareConvertor.toEntity(dayCareDto, address,  owner);
        dayCare = daycareRepository.save(dayCare);

        return daycareConvertor.convert(dayCare);
    }

    @Override
    public List<DayCareDto> listDayCares(DaycareStatus status) {
        List<DayCare> dayCares;
        if (status != null) {
            dayCares = daycareRepository.findByStatus(status);
        } else {
            dayCares = daycareRepository.findAll();
        }
        return dayCares.stream().map(dayCare -> daycareConvertor.convert(dayCare)).collect(Collectors.toList());
    }

    @Override
    public DayCareDto getDayCareById(Integer id) {
        DayCare dayCare = daycareRepository.findById(Long.valueOf(id))
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND, "Daycare not found with id: " + id)
                );
        return daycareConvertor.convert(dayCare);
    }

    @Override
    public DayCareDto getDayCareByEmail(String email) {
        Owner owner = ownerRepository.findByEmail(email);
        if (owner == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Owner not found with email: " + email);
        }
        DayCare dayCare = daycareRepository.findDayCareByOwner(owner);
        if (dayCare == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Daycare not found with email: " + email);
        }
        return daycareConvertor.convert(dayCare);
    }

    @Override
    public DayCareDto updateDayCare(DayCareDto dayCareDto) {
        if (dayCareDto.getId() == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Daycare ID is required"
            );
        }
        DayCare existingDayCare = daycareRepository.findById(dayCareDto.getId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Daycare not found with id: " + dayCareDto.getId()
                ));
        Address existingAddress = existingDayCare.getAddress();

        Address updatedAddress = addressToAddressDto.toEntity(
                dayCareDto.getAddress()
        );

        if (existingAddress != null) {
            updatedAddress.setId(existingAddress.getId());
        }

        updatedAddress = addressRepository.save(updatedAddress);
        existingDayCare.setAddress(updatedAddress);

        existingDayCare.setName(dayCareDto.getName());
        existingDayCare.setTelephone(dayCareDto.getTelephone());
        if( existingDayCare.getStatus() != dayCareDto.getStatus()) {
            existingDayCare.setStatus(changeDaycareStatus(existingDayCare.getOwner(), dayCareDto.getStatus()));
        }

        DayCare dayCare = daycareRepository.save(existingDayCare);

        return daycareConvertor.convert(dayCare);
    }

    private DaycareStatus changeDaycareStatus(User user, @Valid DaycareStatus status) {
        if  (status == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Daycare status is required");
        } else if (status == DaycareStatus.APPROVED) {
            keycloakUserService.updateUserStatus(user.getKeycloakUserId(), true);
            // Valid status, do nothing
        } else {
            keycloakUserService.updateUserStatus(user.getKeycloakUserId(), false);
        }
        return status;
    }

    @Override
    public DayCareApplicationDto daycareRequestByParent(String parentEmail, Long daycareId, ChildRequestDto childRequestDto) {
        Child child = childRepository.findById(childRequestDto.getChild().getId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Child not found with id: " + childRequestDto.getChild().getId()
                ));
        DayCare dayCare = daycareRepository.findById(daycareId).orElseThrow(() ->
                    new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Daycare not found with id: " + daycareId
                ));

        DayCareApplication application = DayCareApplication.builder()
                .child(child)
                .dayCare(dayCare)
                .appliedAt(LocalDateTime.now())
                .status(ApplicationStatus.PENDING)
                .build();


        DayCareApplication res = dayCareApplicationRepository.save(application);

        Long recipientId = dayCare.getId();
        RecipientType recipientType = RecipientType.DAYCARE;
        String title = "New Daycare Application";
        String message = "A new daycare application has been submitted.";
        NotificationType notificationType = NotificationType.APPLICATION;
        String referenceType = "DayCareApplication";
        JsonNullable<Long> referenceId = JsonNullable.of(res.getId());
        notificationService.createNotification(recipientId, recipientType, title, message, notificationType, JsonNullable.of(referenceType), referenceId);

        return dayCareApplicationConvertor.convert(res);
    }

    @Override
    public DaycareDashboardDto getDaycareDashboard(String email) {
        Owner owner = ownerRepository.findByEmail(email);
        if (owner == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Owner not found with email: " + email);
        }
        DayCare dayCare = daycareRepository.findDayCareByOwner(owner);
        if (dayCare == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Daycare not found with email: " + email);
        }

        List<DayCareApplicationDto> applicationList = applicationService.getApplications(null, email, ApplicationStatus.PENDING);

        ApplicationSummaryDto applicationSummaryDto = dayCareApplicationRepository.getApplicationCounts(email);

        DaycareConfig daycareConfig = daycareConfigRepository.findDaycareConfigByDayCare(dayCare);
        Long capasity = 0L;
        if (daycareConfig != null) {
            capasity = daycareConfig.getTotalCapacity();
        }
        Long currentStudentCount = dayCareEnrollmentRepository.countDayCareEnrollmentsByDaycareEmail(owner.getEmail(), EnrollmentStatus.COMPLETED);

        DaycareDashboardDto dashboardDto = DaycareDashboardDto.builder()
                .daycareId(dayCare.getId())
                .totalCapacity(capasity)
                .enrolledChildren(currentStudentCount)
                .applications(applicationSummaryDto)
                .recentApplications(applicationList)
                .occupancyRate(((double)currentStudentCount / (double)capasity * 100))
                .availableSpaces(capasity - currentStudentCount)
                .build();
        return dashboardDto;
    }

    @Override
    public DaycareLogoDto uploadDaycareLogo(Long daycareId, MultipartFile file) {
        return null;
    }

    @Override
    public DaycareLogoDto getDaycareLogo(Long daycareId) {
        return null;
    }
}
