package com.app.service;

import java.util.List;

import com.app.entity.StudentEntity;

public interface IStudentService 
{
	String registerStudent(StudentEntity entity);
	
	String registerGroupStudents(List<StudentEntity> list);
	
	StudentEntity getStudentById(Integer id);
	
	List<StudentEntity> getAllStudents();
		
	List<StudentEntity> findStudentsByCourse(String course);
	
	String updateStudent(StudentEntity entity);
	
	Integer updateStudentFee(String course,Double increasedFare);
	
	String deleteStudentById(Integer id);
	
	Integer deleteStudentByCourse(String course);
	
	
	
	

}
