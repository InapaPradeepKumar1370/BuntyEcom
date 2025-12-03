package com.buntyEcom_BE.buntyEcom_BE;

import com.buntyEcom_BE.buntyEcom_BE.security.config.JwtConfig;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@SpringBootApplication
@EnableConfigurationProperties(JwtConfig.class)
public class BuntyEcomBeApplication {

	public static void main(String[] args) {
		SpringApplication.run(BuntyEcomBeApplication.class, args);
		System.out.println("Working......................................................................");
	}

}
