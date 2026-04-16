package com.example.jenkins_cron_demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
//Below annotation enables scheduling support for the app
//This annotation is required so that @Scheduled methods
//can run automatically
@EnableScheduling
public class JenkinsCronDemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(JenkinsCronDemoApplication.class, args);
	}

}
