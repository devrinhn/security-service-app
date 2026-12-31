package hn.gob.sesal;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class SecurityServiceAppApplication {

	public static void main(String[] args) {
		SpringApplication.run(SecurityServiceAppApplication.class, args);
	}

}
