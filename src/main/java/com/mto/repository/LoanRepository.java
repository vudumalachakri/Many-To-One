package com.mto.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mto.entity.Loan;



public interface LoanRepository extends JpaRepository<Loan, Integer> {

}
