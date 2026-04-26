package dev.nelon.bean_scope;

import org.springframework.beans.factory.ObjectProvider;
import org.springframework.stereotype.Component;

@Component
public class JobRunnerV2 {
	
	private final ObjectProvider<TaskContext> provider;
	
	public JobRunnerV2(ObjectProvider<TaskContext> provider) {
		this.provider = provider;
	}
	
	public void runOnce() {
		TaskContext taskContext = provider.getObject();
		System.out.println("V2 Task id = " + taskContext.getId());
	}
	
}
