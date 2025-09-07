package com.brandenbed.team_dashboard.service;

import com.brandenbed.team_dashboard.model.Query;
import com.brandenbed.team_dashboard.repository.QueryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class QueryService {
    
    @Autowired
    private QueryRepository queryRepository;
    
    public List<Query> getAllQueries() {
        return queryRepository.findAll();
    }
    
    public List<Query> getQueriesByStatus(String status) {
        return queryRepository.findByStatus(status);
    }
    
    public List<Query> getQueriesByTenantId(Long tenantId) {
        return queryRepository.findByTenant_Id(tenantId);
    }
    
    public Optional<Query> getQueryById(Long id) {
        return queryRepository.findById(id);
    }
    
    public Query saveQuery(Query query) {
        return queryRepository.save(query);
    }
    
    public void deleteQuery(Long id) {
        queryRepository.deleteById(id);
    }
}