package com.krillinator.EE_demo_1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

@SpringBootApplication
public class EeDemo1Application {

	public static void main(String[] args) {
		ApplicationContext apc = SpringApplication.run(EeDemo1Application.class, args);

		// ApplicationContext (Bean factory methods for accessing application components) IoC
		ApplicationContext applicationContext = new AnnotationConfigApplicationContext(
				TestConfig.class
		);

		Student student = applicationContext.getBean("testStudentCreation", Student.class);

		System.out.println(student.getUsername());

		// Get ALL beans in IoC (spring)
		for(String s: apc.getBeanDefinitionNames()) {
			System.out.println(s);
		}

	}

}
