package com.mto.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mto.entity.Customer;



public interface CustomerRepository extends JpaRepository<Customer, Integer> {
	

}
