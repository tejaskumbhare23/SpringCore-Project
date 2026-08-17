package com.tejas;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.tejas.controller.EmpController;
import com.tejas.payment.PaymentService;

public class Main {

	public static void main(String[] args) {
		AnnotationConfigApplicationContext context=new AnnotationConfigApplicationContext(AppConfig.class);
		System.out.println("Spring Container started");
		
		EmpController controller = context.getBean(EmpController.class);
		controller.addEmp();
		
		PaymentService paymentservice = context.getBean(PaymentService.class);
		paymentservice.pay();
		
		context.close();
	}
}
