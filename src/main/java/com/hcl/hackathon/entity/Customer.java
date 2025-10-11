package com.hcl.hackathon.entity;

import jakarta.persistence.*;
import java.util.Set;
import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;

@Entity
@Table(name = "customer")
@JsonIdentityInfo(generator = ObjectIdGenerators.PropertyGenerator.class, property = "id")

public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long customerId;

    private String fullName;
    private String email;
    private String phoneNumber;

    @ManyToMany
    @JoinTable(
        name = "customer_beneficiary",
        joinColumns = @JoinColumn(name = "customer_id"),
        inverseJoinColumns = @JoinColumn(name = "beneficiary_id")
    )
    private Set<Beneficiary> beneficiaries;

    // getters and setters
    public Long getId() { return customerId; }
    public void setId(Long id) { this.customerId = id; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

    public Set<Beneficiary> getBeneficiaries() { return beneficiaries; }
    public void setBeneficiaries(Set<Beneficiary> beneficiaries) { this.beneficiaries = beneficiaries; }
}
