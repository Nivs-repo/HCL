package com.hcl.hackathon.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class BeneficiaryDTO {
private Long beneficiaryId;
private String beneficiaryName;
private String beneficiaryAccountNumber;
private String accountType;
private LocalDateTime createdAt;
}