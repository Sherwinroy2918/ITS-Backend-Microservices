package com.deloitte;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;

@SpringBootApplication
public class IssueServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(IssueServiceApplication.class, args);
	}
	// to use swagger for api testing
			@Bean
		    OpenAPI userMicroserviceOpenAPI() {
		        return new OpenAPI() .info(new Info()
		        		                 .title("Issue Service")
		                                 .description("Issue Microservice")
		                                 .version("1.0"));
		    }
			

}
