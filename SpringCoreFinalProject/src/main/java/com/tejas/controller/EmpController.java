package com.tejas.controller;

import org.springframework.stereotype.Controller;

import com.tejas.service.EmpService;

@Controller
public class EmpController {

	private final EmpService service;
	
	public EmpController(EmpService service) {
		this.service=service;
		System.out.println("!@#$");
	}
	
	public void addEmp() {
		System.out.println("Controller received request");
		service.addEmp();
	}
}
