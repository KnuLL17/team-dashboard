package com.brandenbed.team_dashboard.model;

import javax.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "queries")
public class Query {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String title;
    private String description;
    private LocalDate createdDate;
    private String status; // e.g., Pending, In Progress, Resolved
    
    @ManyToOne
    @JoinColumn(name = "tenant_id")
    private Tenant tenant;
    
    // Constructors
    public Query() {
        this.createdDate = LocalDate.now();
        this.status = "Pending";
    }
    
    public Query(String title, String description, Tenant tenant) {
        this.title = title;
        this.description = description;
        this.tenant = tenant;
        this.createdDate = LocalDate.now();
        this.status = "Pending";
    }
    
    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public LocalDate getCreatedDate() { return createdDate; }
    public void setCreatedDate(LocalDate createdDate) { this.createdDate = createdDate; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    
    public Tenant getTenant() { return tenant; }
    public void setTenant(Tenant tenant) { this.tenant = tenant; }
}