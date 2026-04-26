package dev.nelon.di.printer;

import dev.nelon.di.service.GreetingService;
import org.springframework.stereotype.Component;

@Component
public class GreetingPrinterConstructor {
	private final GreetingService greetingService;
	
	public GreetingPrinterConstructor(GreetingService greetingService) {
		this.greetingService = greetingService;
	}
	
	public void print(String name) {
		System.out.println("Constructor: " + greetingService.greet(name));
	}
}
