package com.brandenbed.team_dashboard.service;

import com.brandenbed.team_dashboard.model.Tenant;
import com.brandenbed.team_dashboard.repository.TenantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TenantService {
    
    @Autowired
    private TenantRepository tenantRepository;
    
    public List<Tenant> getAllTenants() {
        return tenantRepository.findAll();
    }
    
    public List<Tenant> getTenantsByPropertyId(Long propertyId) {
        return tenantRepository.findByPropertyId(propertyId);
    }
    
    public List<Tenant> searchTenantsByName(String name) {
        return tenantRepository.findByNameContaining(name);
    }
    
    public Optional<Tenant> getTenantById(Long id) {
        return tenantRepository.findById(id);
    }
    
    public Tenant saveTenant(Tenant tenant) {
        return tenantRepository.save(tenant);
    }
    
    public void deleteTenant(Long id) {
        tenantRepository.deleteById(id);
    }
}