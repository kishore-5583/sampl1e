package com.ait.jpa;

import java.util.Optional;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

import com.ait.jpa.Repositories.StudentRepo;
import com.ait.jpa.student.Student;

@SpringBootApplication
//@ComponentScan(basePackages = "com.ait")
//@EnableJpaRepositories(basePackages = "com.ait.Repositories")
//@EntityScan(basePackages = "com.ait.student")
public class DataJpa1PractiseApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext context = SpringApplication.run(DataJpa1PractiseApplication.class, args);
		StudentRepo sr = context.getBean(StudentRepo.class);
		Student s = context.getBean(Student.class);
		System.out.println(s.hashCode());
		if(sr.existsById(2)) {
		     Optional<Student> op = sr.findById(2);
			System.out.println(op.toString());
			System.out.println("Id already present change the data");
		}else {
			s.setAge(13);
			s.setGender("Female");
			s.setId(2);
			s.setName("Rani");
			sr.save(s);
			if(sr.existsById(2)) {
				System.out.println("Data inseted Successfully");
			}else {
				System.out.println("Data Insertion Failed");
			}
		}
//     below code is for inserting save()
//		Student s = new Student();
//		s.setAge(12);
//		s.setGender("Male");
//		s.setId(4);
//		s.setName("Ram");
//		 sr.save(s);
//		if(sr.existsById(4)) {
//			System.out.println("Record Inserted Successfully");
//		}else {
//			System.out.println("Insertion Failed");
//		}
//		below code is findby id
//		Optional<Student> s = sr.findById(4);
//		System.out.println(s);
		
//		System.out.println(sr.count()); // to find total no of records
		

//		System.out.println(sr.existsById(4)); // existsById() returns true if record true else return false
		
		
//		sr.deleteById(2);
//		if(sr.existsById(2)) {
//			System.out.println("Recorde deleted Successfully");
//		}else {
//			System.out.println("record not deleted Successfully");
//		}
		
		
	}

}
