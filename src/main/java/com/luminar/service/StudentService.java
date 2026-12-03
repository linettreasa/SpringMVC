package com.luminar.service;

import java.util.List;
import java.util.Optional;

import com.luminar.beans.StudentBean;

public interface StudentService {
	void saveStudent(StudentBean student);
	int updateStudent(StudentBean student);
	int deleteStudent(int id);
	List<StudentBean> getStudentDetails();
	
	Optional<StudentBean> getStudentDetailsById(int id);
	
}
