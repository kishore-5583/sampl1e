package com.ait.jpa.Repositories;

import org.springframework.data.repository.CrudRepository;

import com.ait.jpa.student.Student;
public interface StudentRepo extends CrudRepository<Student, Integer>{

}
