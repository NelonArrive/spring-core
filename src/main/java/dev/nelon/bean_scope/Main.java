package dev.nelon.bean_scope;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
	public static void main(String[] args) {
		AnnotationConfigApplicationContext context =
			new AnnotationConfigApplicationContext("dev.nelon.bean_scope");
		
		System.out.println("=== Version 1 ===");
		JobRunnerV1 v1 = context.getBean(JobRunnerV1.class);
		
		v1.runOnce();
		v1.runOnce();
		v1.runOnce();
		
		System.out.println("\n=== Version 2 ===");
		JobRunnerV2 v2 = context.getBean(JobRunnerV2.class);
		
		v2.runOnce();
		v2.runOnce();
		v2.runOnce();
		
		context.close();
	}
}
