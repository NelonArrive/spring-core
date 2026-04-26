package dev.nelon.di.printer;

import dev.nelon.di.service.GreetingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class GreetingPrinterSetter {
	
	private GreetingService greetingService;
	
	@Autowired
	public void setGreetingService(
		@Qualifier("formalGreetingService") GreetingService greetingService
	) {
		this.greetingService = greetingService;
	}
	
	public void print(String name) {
		System.out.println("Setter: " + greetingService.greet(name));
	}
}
