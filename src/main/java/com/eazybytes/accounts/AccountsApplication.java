package com.eazybytes.accounts;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

import io.swagger.v3.oas.annotations.ExternalDocumentation;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import io.swagger.v3.oas.models.OpenAPI;


@SpringBootApplication
@EnableJpaAuditing(auditorAwareRef = "auditAwareImpl")
@OpenAPIDefinition(info=@Info(
			title= "Account MicroService Rest Api documentation",
			description = "EazyBank Accounts microservice Rest Api Documentation",
			version="v1",
			contact = @Contact(
					name = "Abhijeet Shinde",
					email= "abhi.shinde.230301@gmail.com"
					
								),
			license = @License(
					name= "Apache 2.0"
					) 
			
				),
			externalDocs=@ExternalDocumentation(
						description = "EazyBank Accounts MicroService Api Documentation",
						url="https://www.eazybytes.com/swagger-ui.html"
					)

		)
public class AccountsApplication {
 
	public static void main(String[] args) {
		SpringApplication.run(AccountsApplication.class, args);
	}

	@Bean
	public OpenAPI getOpenAPI()
	{
		return new OpenAPI();
	}
}
