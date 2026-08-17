package com.tejas.aspect;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {
	
	@Before("execution(*com.tejas.service.*.*(..))")
	public void logBefore() {
		System.out.println("AOP : Service method started");
	}
}
