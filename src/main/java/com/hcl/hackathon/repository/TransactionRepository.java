package com.hcl.hackathon.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hcl.hackathon.entity.Transac;

public interface TransactionRepository extends JpaRepository<Transac, Long> {
    // Add custom query methods if necessary
}

