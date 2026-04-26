package dev.nelon.bean_scope;

import org.springframework.stereotype.Component;

@Component
public class JobRunnerV1 {
	
	private final TaskContext taskContext;
	
	public JobRunnerV1(TaskContext taskContext) {
		this.taskContext = taskContext;
	}
	
	public void runOnce() {
		System.out.println("V1 Task id = " + taskContext.getId());
	}

}
