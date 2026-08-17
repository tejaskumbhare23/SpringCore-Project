package com.tejas.repo;

import org.springframework.stereotype.Repository;

@Repository
public class EmpRepo {
	public void saveEmp() {
		System.out.println("Employee saved in DB");
	}
	
}
