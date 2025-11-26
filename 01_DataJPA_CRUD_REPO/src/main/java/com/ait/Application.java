package com.ait;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.ait.Entity.Student;
import com.ait.Repositories.StudentRepo;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		ConfigurableApplicationContext context = SpringApplication.run(Application.class, args);
		StudentRepo sr = context.getBean(StudentRepo.class);
		Student s = context.getBean(Student.class);
		Iterable<Student> list = sr.findAll();
		System.out.println(list);
//		s.setId(2);
//		s.setName("Rupesh");
//		s.setGender("Male");
//		s.setAge(23);
//		if(sr.save(s)!=null) {
//			System.out.println("Record Inserted");
//		}else {
//			System.out.println("Insetion Failesd");
//		}
		
	}

}
