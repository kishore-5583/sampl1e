package com.ait.Repositories;

import org.springframework.data.repository.CrudRepository;

import com.ait.Entity.Student;

public  interface StudentRepo extends CrudRepository<Student, Integer>{

}
