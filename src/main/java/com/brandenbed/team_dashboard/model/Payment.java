package com.brandenbed.team_dashboard.model;

import javax.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "payments")
public class Payment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Double amount;

    private String paymentType; // e.g., Cash, Credit Card, Bank Transfer
    private String transactionId;
    private LocalDate paymentDate;
    private String status; // e.g., Pending, Completed, Failed

    @ManyToOne
    @JoinColumn(name = "property_id")
    private Property property;

    @ManyToOne
    @JoinColumn(name = "tenant_id")
    private Tenant tenant;

    // transient IDs for form binding
    @Transient
    private Long propertyId;

    @Transient
    private Long tenantId;

    // Constructors
    public Payment() {
        this.paymentDate = LocalDate.now();
        this.status = "Pending";
    }

    public Payment(Double amount, String paymentType, String transactionId, Property property, Tenant tenant) {
        this.amount = amount;
        this.paymentType = paymentType;
        this.transactionId = transactionId;
        this.property = property;
        this.tenant = tenant;
        this.paymentDate = LocalDate.now();
        this.status = "Pending";
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Double getAmount() { return amount; }
    public void setAmount(Double amount) { this.amount = amount; }

    public String getPaymentType() { return paymentType; }
    public void setPaymentType(String paymentType) { this.paymentType = paymentType; }

    public String getTransactionId() { return transactionId; }
    public void setTransactionId(String transactionId) { this.transactionId = transactionId; }

    public LocalDate getPaymentDate() { return paymentDate; }
    public void setPaymentDate(LocalDate paymentDate) { this.paymentDate = paymentDate; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Property getProperty() { return property; }
    public void setProperty(Property property) { this.property = property; }

    public Tenant getTenant() { return tenant; }
    public void setTenant(Tenant tenant) { this.tenant = tenant; }

    public Long getPropertyId() { return propertyId; }
    public void setPropertyId(Long propertyId) { this.propertyId = propertyId; }

    public Long getTenantId() { return tenantId; }
    public void setTenantId(Long tenantId) { this.tenantId = tenantId; }
}
