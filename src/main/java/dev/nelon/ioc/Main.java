package dev.nelon.ioc;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
	public static void main(String[] args) {
		AnnotationConfigApplicationContext context =
			new AnnotationConfigApplicationContext(IoCConfig.class);
		
		UserMessagePrinter userMessagePrinter = context.getBean(UserMessagePrinter.class);
		userMessagePrinter.printMessage("Nelon");
	}
}
