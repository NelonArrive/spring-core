package dev.nelon;

import dev.nelon.aop.Loggable;
import org.springframework.stereotype.Component;

@Component
public class TaskExecutor {
	
	private final Task task;
	
	public TaskExecutor(Task task) {
		this.task = task;
	}
	
	@Loggable(value = "ERROR", times = 3)
	public void execute() {
		System.out.printf("Execute task with name %s, total seconds &s%n", task.getName(), task.getDuration());
	}
}
