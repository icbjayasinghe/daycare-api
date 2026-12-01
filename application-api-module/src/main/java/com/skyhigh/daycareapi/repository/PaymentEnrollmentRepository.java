package com.skyhigh.daycareapi.repository;

import com.skyhigh.daycareapi.billing.billingapimodule.model.ChildPaymentEnrollment;
import com.skyhigh.domainmodule.model.Parent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PaymentEnrollmentRepository extends JpaRepository<ChildPaymentEnrollment, Long> {
}
