package dev.nelon.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class LoggingAspect {
	
	@Before("execution(* dev.nelon.TaskManager.*(..))")
	public void logBefore(JoinPoint joinPoint) {
		System.out.println("Call before method: " + joinPoint.getSignature().getName());
	}
	
	@AfterReturning(
		value = "execution(* dev.nelon.TaskManager.*(..))",
		returning = "result"
	)
	public void logAfterReturning(
		JoinPoint joinPoint,
		Object result
	) {
		System.out.println("After returning result: " +
			joinPoint.getSignature().getName() + " result=" + result);
	}
	
	@AfterThrowing(
		value = "execution(* dev.nelon.TaskManager.*(..))",
		throwing = "e"
	)
	public void afterThrowing(JoinPoint joinPoint, Exception e) {
		System.out.println("After throwing: " + e.getMessage());
	}
	
	@After(value = "execution(* dev.nelon.TaskManager.*(..))")
	public void after(JoinPoint joinPoint) {
		System.out.println("After calling result: " + joinPoint.getSignature().getName());
	}
	
	@Around("execution(* dev.nelon.TaskManager.*(..))")
	public Object logAround(
		ProceedingJoinPoint proceedingJoinPoint
	) throws Throwable {
		System.out.println("Before method");
		Object result = proceedingJoinPoint.proceed();
		System.out.println("After method");
		return result;
	}
	
	@Before("@annotation(loggable)")
	public void log(JoinPoint joinPoint, Loggable loggable) {
		for (int i = 0; i < loggable.times(); i++) {
			System.out.printf("LOG %s: before method=%s\n",
				loggable.value(),
				joinPoint.getSignature().getName());
		}
	}
}
