package com.health.monitoring;

import org.springframework.boot.SpringApplication;

public class TestHealthMonitoringApplication {

	public static void main(String[] args) {
		SpringApplication.from(HealthMonitoringApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
