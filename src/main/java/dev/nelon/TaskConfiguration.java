package dev.nelon;

import org.springframework.context.annotation.*;

@Configuration
public class TaskConfiguration {
	
	@Bean
	public Task task() {
		return new Task("task", 60);
	}
	
	@Bean
	public TaskManager taskManager(Task task) {
		return new TaskManager(task);
	}
	
}
