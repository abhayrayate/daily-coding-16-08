package in.abhayit;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import in.abhayit.Service1.StudentService1;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		ConfigurableApplicationContext context = SpringApplication.run(Application.class, args);
		StudentService1 studentserve = context.getBean(StudentService1.class);
		studentserve.meth1();
		studentserve.meth2();

		
	
		
		
		
	
	}

}
