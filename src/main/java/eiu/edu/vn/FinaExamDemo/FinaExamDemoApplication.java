package eiu.edu.vn.FinaExamDemo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class FinaExamDemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(FinaExamDemoApplication.class, args);
	}

}
