package com.vcube.springbootemployee.util;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.stereotype.Component;
import com.vcube.springbootemployee.SpringbootemployeeApplication;
import jakarta.annotation.PostConstruct;

@Component
//********will be working only when system or app runs for 1st time **********
@Aspect
@EnableAspectJAutoProxy(proxyTargetClass = true)
//it works for methdos and anotation of business logic
// aspect is used for cross cutting when we dont want to add irrelavant to business logic we keep them in aspect class like this
// have couple of advice like:-before ,after , around function,method ,class , @component 
//pointcut types :-within-classlevel,execute-methodlevel , target:class , @target:anotated like component service ,@annotation like posmapping 
public class LoggerAspect {

// it says about where on which method/class/bean/anomation should applied advice
	@Pointcut("execution(* com.vcube.springbootemployee.service.*.*(..))")
	private void asp() {}
	
	@PostConstruct
	public void init() {
	    System.out.println("LoggerAspect bean initialized!");
	}

	//this specifies says what to do and advice we should apply and  method with cross cutting logic should be executed 
	@Around("asp()")
	public Object loger( ProceedingJoinPoint joinPoint) throws Throwable {
		System.out.println("from aspect class and from log method");
		Object val =joinPoint.proceed();
	
		System.out.println("from aspect class and from log after  method");
		
		return val;
	}
	
}
