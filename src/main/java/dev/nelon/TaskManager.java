package dev.nelon;

import dev.nelon.aop.Loggable;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;

@Component
//@Scope("prototype")
public class TaskManager {
	
	private final Task task;

	public TaskManager(Task task) {
		this.task = task;
	}
	
//	@Autowired
//	public void setTask(Task task) {
//		this.task = task;
//	}
	
	@PostConstruct
	public void postConstruct() {
		System.out.println("postConstruct");
	}
	
	@PreDestroy
	public void preDestroy() {
		System.out.println("preDestroy");
	}
	
	@Loggable(times = 4)
	public Integer printTask() {
		System.out.println("Current task: " + task.toString());
//		throw new RuntimeException("Exception in taskManager");
		return task.getDuration();
	}
}
