package com.brandenbed.team_dashboard.repository;

import com.brandenbed.team_dashboard.model.Query;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QueryRepository extends JpaRepository<Query, Long> {
    List<Query> findByStatus(String status);
    List<Query> findByTenant_Id(Long tenantId);
}