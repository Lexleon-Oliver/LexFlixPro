package net.ddns.lexflix.backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class LexflixBackendApplication {

	public static void main(String[] args) {
		SpringApplication.run(LexflixBackendApplication.class, args);
	}

}
