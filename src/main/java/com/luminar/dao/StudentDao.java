package com.luminar.dao;

import java.util.List;
import java.util.Optional;

import com.luminar.beans.StudentBean;

public interface StudentDao {
	
	void insertStudent(StudentBean student);
	int updateStudentRecord(StudentBean student);
	int removeStudentById(int id);
	
	List<StudentBean> fetchAllStudents();
	
	Optional<StudentBean> fetchStudentsById(int id);
	
	
	
}
