package in.jsp;

import org.springframework.beans.factory.InitializingBean;
import org.springframework.stereotype.Component;

@Component
public class LoggerService implements InitializingBean{

	@Override
	public void afterPropertiesSet() throws Exception {
		System.out.println("Start Logger Service");
		
	}

}
