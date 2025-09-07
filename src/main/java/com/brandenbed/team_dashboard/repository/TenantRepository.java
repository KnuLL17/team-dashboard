package com.brandenbed.team_dashboard.repository;

import com.brandenbed.team_dashboard.model.Tenant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TenantRepository extends JpaRepository<Tenant, Long> {
    List<Tenant> findByPropertyId(Long propertyId);
    List<Tenant> findByNameContaining(String name);
}