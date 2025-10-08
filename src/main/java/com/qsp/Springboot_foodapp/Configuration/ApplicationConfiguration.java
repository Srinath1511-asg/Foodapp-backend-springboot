package com.qsp.Springboot_foodapp.Configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import springfox.documentation.builders.RequestHandlerSelectors;
import springfox.documentation.spi.DocumentationType;
import springfox.documentation.spring.web.plugins.Docket;
import springfox.documentation.swagger2.annotations.EnableSwagger2;
import springfox.documentation.service.VendorExtension;
import springfox.documentation.service.ApiInfo;
import springfox.documentation.service.Contact;
import java.util.*;
@Configuration
@EnableSwagger2

public class ApplicationConfiguration {
	
	@Bean
	public Docket getDocket(){
		Contact contact = new Contact("TestYantra", "www.testYantra.com", "testYantra@email.com");
		List<VendorExtension> vendorExtension = new ArrayList<>();

		ApiInfo apiInfo = new ApiInfo("FoodApp", "food api for in house order", "1.01", "www.testyantra.com", contact,
				"1 year free service", "www.testyantra.com", vendorExtension);
		return new Docket(DocumentationType.SWAGGER_2).select()
				.apis(RequestHandlerSelectors.basePackage("com.qsp.Springboot_foodapp")).build()
				.apiInfo(apiInfo).useDefaultResponseMessages(false);
		
	}

}
