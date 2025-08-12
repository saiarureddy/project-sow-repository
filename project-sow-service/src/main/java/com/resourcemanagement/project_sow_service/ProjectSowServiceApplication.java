package com.resourcemanagement.project_sow_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableDiscoveryClient
@EnableJpaAuditing
public class ProjectSowServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(ProjectSowServiceApplication.class, args);
	}

}
