package com.app.rest;

import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.app.entity.StudentEntity;
import com.app.service.IStudentService;
import com.app.vo.StudentVO;

@RestController
@RequestMapping("/student-api")
public class StudentRestController
{
	@Autowired
	private IStudentService service;
	
	@GetMapping("/find/{id}")
	public ResponseEntity<String> getStudentById(@PathVariable Integer id)
	{
		StudentEntity studentById = service.getStudentById(id);
		return new ResponseEntity<String>(studentById.toString(),HttpStatus.OK);
	}
	
	@GetMapping("/findAll")
	public ResponseEntity<String> getAllStudents()
	{
		List<StudentEntity> studentById = service.getAllStudents();
		return new ResponseEntity<String>(studentById.toString(),HttpStatus.OK);
	}
	
	@PostMapping("/save")
	public ResponseEntity<String> saveStudent(@RequestBody StudentVO vo)
	{
		StudentEntity entity= new StudentEntity();
		BeanUtils.copyProperties(vo, entity);
		String registerStudent = service.registerStudent(entity);
		
		
		return new ResponseEntity<String>(registerStudent,HttpStatus.OK);
	}
	
	@PostMapping("/saveAll")
	public ResponseEntity<String> saveStudents(@RequestBody List<StudentVO> list)
	{
		List<StudentEntity> list2 = list.stream().map(vo->{StudentEntity entity= new StudentEntity();
								BeanUtils.copyProperties(vo, entity);
								return entity;}).toList();
		
		String registerGroupStudents = service.registerGroupStudents(list2);
		
		
		return new ResponseEntity<String>(registerGroupStudents,HttpStatus.OK);
	}

}
