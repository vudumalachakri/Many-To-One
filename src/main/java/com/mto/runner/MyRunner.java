package com.mto.runner;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.mto.entity.Loan;
import com.mto.repository.LoanRepository;
@Component
public class MyRunner implements CommandLineRunner {

	
	@Autowired
	LoanRepository loanRepo;
	
	
	@Override
	@Transactional
	public void run(String... args) throws Exception {
		/*
		Loan loan1=new Loan();
		loan1.setLoadId(111);
		loan1.setLoanType("PERSONAL");
		loan1.setAmount(400000.0);
		
		Loan loan2=new Loan();
		loan2.setLoadId(222);
		loan2.setLoanType("VEHICLE");
		loan2.setAmount(300000.0);
		
		Loan loan3=new Loan();
		loan3.setLoadId(333);
		loan3.setLoanType("Gold");
		loan3.setAmount(100000.0);
		
		Customer customer =new Customer();
		customer.setCustomer_id(1);
		customer.setCustomerName("John");
		customer.setContact(9123456719L);
		*/
		//loan1.setCustomer(customer);
		//loanRepo.save(loan1);
		
		//loan2.setCustomer(customer);
		//loanRepo.save(loan2);
		
		//loan3.setCustomer(customer);
		//loanRepo.save(loan3);
		/*
		Loan loan=loanRepo.findById(111).get();
		System.out.println("Loan Type:" + loan.getLoanType());
		Customer customer = loan.getCustomer();
		//System.out.println("Customer Name :" +customer.getCustomerName());
        */
		//loanRepo.deleteById(333);
		List<Loan> loans = loanRepo.findAll();
	}

}
