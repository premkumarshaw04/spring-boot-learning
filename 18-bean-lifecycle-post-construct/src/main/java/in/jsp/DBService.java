package in.jsp;

import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;

@Component
public class DBService {
	
	@PostConstruct
	public void initializeDB() {
		System.out.println("DB initialized [Initialization callback using Post Construct]");
	}
}
