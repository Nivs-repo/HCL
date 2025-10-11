package com.hcl.hackathon.entity;

import java.math.BigDecimal;
import java.util.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Entity
@Data
public class Transac {
    
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long transactionId;
    private Long accountId;
    private BigDecimal amount;
    private String remarks;
    private String transactionType;
    private Date transactionDate;
    
    public Transac(Long accountId, BigDecimal amount, String remarks, String transactionType) {
		this.accountId = accountId;
		this.amount = amount;
		this.remarks = remarks;
		this.transactionType = transactionType;
	}

}
