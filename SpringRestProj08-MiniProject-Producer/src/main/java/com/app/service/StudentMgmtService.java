package com.app.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.app.entity.StudentEntity;
import com.app.repository.IStudentRepository;

@Service
public class StudentMgmtService implements IStudentService
{
	@Autowired
	private IStudentRepository repo;

	
	@Override
	public String registerStudent(StudentEntity entity)
	{
		StudentEntity save = repo.save(entity);
		return "Student data recorded with id: "+save.getId();
	}

	@Override
	public String registerGroupStudents(List<StudentEntity> list) 
	{
		List<StudentEntity> saveAll = repo.saveAll(list);
		return saveAll.size()+" no. of records added to d/b.";
	}

	
	@Override
	public StudentEntity getStudentById(Integer id)
	{
		Optional<StudentEntity> byId = repo.findById(id);
		
		return byId.orElseThrow(()->new IllegalArgumentException("Invalid id"));
		
		
	}

	
	@Override
	public String updateStudent(StudentEntity entity) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Integer updateStudentFee(String course, Double increasedFare) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String deleteStudentById(Integer id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Integer deleteStudentByCourse(String course) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<StudentEntity> getAllStudents() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<StudentEntity> findStudentsByCourse(String course) {
		// TODO Auto-generated method stub
		return null;
	}

}
