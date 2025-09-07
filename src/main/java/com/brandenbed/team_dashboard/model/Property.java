package com.brandenbed.team_dashboard.model;

import javax.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "properties")
public class Property {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String name;
    
    private String address;
    private String type; // e.g., Apartment, House, Commercial
    private Integer numberOfUnits;
    private String status; // e.g., Active, Inactive, Maintenance
    
    @OneToMany(mappedBy = "property", cascade = CascadeType.ALL)
    private List<Tenant> tenants = new ArrayList<>();
    
    @OneToMany(mappedBy = "property", cascade = CascadeType.ALL)
    private List<Payment> payments = new ArrayList<>();
    
    // Constructors
    public Property() {}
    
    public Property(String name, String address, String type, Integer numberOfUnits, String status) {
        this.name = name;
        this.address = address;
        this.type = type;
        this.numberOfUnits = numberOfUnits;
        this.status = status;
    }
    
    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    
    public Integer getNumberOfUnits() { return numberOfUnits; }
    public void setNumberOfUnits(Integer numberOfUnits) { this.numberOfUnits = numberOfUnits; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    
    public List<Tenant> getTenants() { return tenants; }
    public void setTenants(List<Tenant> tenants) { this.tenants = tenants; }
    
    public List<Payment> getPayments() { return payments; }
    public void setPayments(List<Payment> payments) { this.payments = payments; }
}