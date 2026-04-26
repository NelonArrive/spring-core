package dev.nelon.di.service;

import org.springframework.stereotype.Component;

@Component
public class FormalGreetingService implements GreetingService {
	@Override
	public String greet(String name) {
		return "Good afternoon, Mr. " + name + ".";
	}
}
