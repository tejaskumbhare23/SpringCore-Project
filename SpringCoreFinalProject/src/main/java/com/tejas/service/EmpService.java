package com.tejas.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.tejas.repo.EmpRepo;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Service
public class EmpService {
	private final EmpRepo repo;
	

	@Value("${employee.name}") 
	private String employeeName;
	
	@Value("${employee.role}") 
	private String employeeRole;

	public  EmpService(EmpRepo repo) {
		this.repo=repo;
		System.out.println("EmpService bean created");
	} 
	
	
	
	public void addEmp() {
		System.out.println("Employee Name :" +employeeName);
		System.out.println("Employee Role :" +employeeRole);
		 repo.saveEmp();
	}
	
	@PreDestroy
	public void destroy() {
		System.out.println("EmployeeService destroyed");
	}
		
	@PostConstruct
	public void init() {
		System.out.println("EmpService Initialized....");
	}
	}

