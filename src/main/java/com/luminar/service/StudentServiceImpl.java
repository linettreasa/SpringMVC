package com.luminar.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.luminar.beans.StudentBean;
import com.luminar.dao.StudentDao;


@Service
public class StudentServiceImpl implements StudentService{
	
	@Autowired
	private StudentDao studentDao;
	
	@Override
	public void saveStudent(StudentBean student) {
		studentDao.insertStudent(student);
	}
		
	@Override
	public int updateStudent(StudentBean student) {
		return studentDao.updateStudentRecord(student);
	}
	
	@Override
	public int deleteStudent(int id) {
		return studentDao.removeStudentById(id);
	}
	
	@Override
	public List<StudentBean> getStudentDetails() {
		
		return studentDao.fetchAllStudents();
	}
		
	@Override
	public Optional<StudentBean> getStudentDetailsById(int id) {
		
		return studentDao.fetchStudentsById(id);
	}
}
