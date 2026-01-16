package growth.forward.JobApplicationManager;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.kafka.annotation.EnableKafka;

@EnableKafka
@SpringBootApplication
public class JobApplicationManagerApplication {

	public static void main(String[] args) {
		SpringApplication.run(JobApplicationManagerApplication.class, args);
	}

}
