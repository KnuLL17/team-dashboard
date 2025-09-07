package com.brandenbed.team_dashboard.repository;

import com.brandenbed.team_dashboard.model.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long> {
    List<Payment> findByProperty_Id(Long propertyId);
    List<Payment> findByTenant_Id(Long tenantId);
    List<Payment> findByPaymentDateBetween(LocalDate startDate, LocalDate endDate);
    List<Payment> findByStatus(String status);
}