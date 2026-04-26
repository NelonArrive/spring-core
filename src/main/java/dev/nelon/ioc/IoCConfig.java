package dev.nelon.ioc;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class IoCConfig {
	
	@Bean
	public UserMessageService userMessageService() {
		return new UserMessageService();
	}
	
	@Bean
	public UserMessagePrinter userMessagePrinter(@Autowired(required = false) UserMessageService userMessageService) {
		return new UserMessagePrinter(userMessageService);
	}
}
