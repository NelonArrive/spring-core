package dev.nelon.di.printer;

import dev.nelon.di.service.GreetingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class GreetingPrinterField {
	
	@Autowired
	private GreetingService greetingService;
	
	public void print(String name) {
		System.out.println("Field: " + greetingService.greet(name));
	}
}
