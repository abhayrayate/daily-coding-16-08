package in.abhayit.Service1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.abhayit.Dao.Student1;
import in.abhayit.Repository.StudentRepository;


@Service
public class StudentService1 {	
	@Autowired
	private StudentRepository studentrepo;
	
	public void meth1() {
		System.out.println("Insert the data into Database ");
		Student1  s= new Student1();
		s.setId(203);
		s.setName("swapna");
		s.setRank(3434l);
		s.setGender("MALE");
		
		studentrepo.save(s);
		System.out.println("Data Inserted Successfully");
	
	}
	public void meth2() {
		System.out.println("Retrive the data  ");
		    
		 Iterable<Student1> all = studentrepo.findAll();
		 all.forEach(System.out::println);
          
		System.out.println("Data Retrived...........");
		
	}

	
}
