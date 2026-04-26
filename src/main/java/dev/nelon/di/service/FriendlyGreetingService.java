package dev.nelon.di.service;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Primary
@Component
public class FriendlyGreetingService implements GreetingService {
	@Override
	public String greet(String name) {
		return "Hey, " + name + "! Nice to see you!";
	}
}
