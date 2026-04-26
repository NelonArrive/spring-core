package dev.nelon.di;

import dev.nelon.di.printer.GreetingPrinterConstructor;
import dev.nelon.di.printer.GreetingPrinterField;
import dev.nelon.di.printer.GreetingPrinterSetter;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
	public static void main(String[] args) {
		
		ApplicationContext context =
			new AnnotationConfigApplicationContext(DiConfig.class);
		
		GreetingPrinterConstructor constructor =
			context.getBean(GreetingPrinterConstructor.class);
		
		GreetingPrinterField field =
			context.getBean(GreetingPrinterField.class);
		
		GreetingPrinterSetter setter =
			context.getBean(GreetingPrinterSetter.class);
		
		constructor.print("Pasha");
		field.print("Pasha");
		setter.print("Pasha");
	}
}
