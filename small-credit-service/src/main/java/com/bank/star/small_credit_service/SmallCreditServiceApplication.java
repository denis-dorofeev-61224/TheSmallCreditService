package com.bank.star.small_credit_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SmallCreditServiceApplication {

	public static void main(String[] args) {

		SpringApplication.run(SmallCreditServiceApplication.class, args);
		System.out.println(" Hi, user! This is a small credit service for a bank.");
	}

}
