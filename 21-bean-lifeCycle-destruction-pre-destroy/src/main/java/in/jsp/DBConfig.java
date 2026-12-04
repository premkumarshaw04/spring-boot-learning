package in.jsp;

import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Component
public class DBConfig {
	
	@PostConstruct
	void initializeDB() {
		System.out.println("Initialize DB");
	}
	
	@PreDestroy
	void releaseDBResource() {
		System.out.println("Releasing resource");
	}
}