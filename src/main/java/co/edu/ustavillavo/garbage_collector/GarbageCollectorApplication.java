package co.edu.ustavillavo.garbage_collector;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
public class GarbageCollectorApplication {

	public static void main(String[] args) {
		SpringApplication.run(GarbageCollectorApplication.class, args);
	}

}
