package org.nioun.essentials.marchambulant;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class MarchambulantApplication {

	public static void main(String[] args) {
		SpringApplication.run(MarchambulantApplication.class, args);
	}

	    // Example for a traditional Spring MVC setup
   /*  @Bean
    public CommonsMultipartResolver multipartResolver() {
        CommonsMultipartResolver multipartResolver = new CommonsMultipartResolver();
        multipartResolver.setMaxUploadSize(10485760); // Set max file size (e.g., 10MB)
        return multipartResolver;
    } */

}
