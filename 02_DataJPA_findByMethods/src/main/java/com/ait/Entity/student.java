package com.ait.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class student {
@Id
Integer id;
Integer age;
String gender;
String name;
public Integer getId() {
	return id;
}
public void setId(Integer id) {
	this.id = id;
}
public Integer getAge() {
	return age;
}
public void setAge(Integer age) {
	this.age = age;
}
public String getGender() {
	return gender;
}
public void setGender(String gender) {
	this.gender = gender;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
@Override
public String toString() {
	return "student [id=" + id + ", age=" + age + ", gender=" + gender + ", name=" + name + "]";
}
}
