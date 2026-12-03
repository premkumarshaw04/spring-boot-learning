package in.jsp;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class Config {
	@Bean(initMethod = "initializeLogger")
	public LoggerService logger() {
		return new LoggerService();
	}
}
