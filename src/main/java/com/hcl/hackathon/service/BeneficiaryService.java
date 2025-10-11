package com.hcl.hackathon.service;

import java.util.List;

import com.hcl.hackathon.entity.Beneficiary;

public interface BeneficiaryService {

	List<Beneficiary> getBeneficiariesByCustomerId(Long customerId);

}
