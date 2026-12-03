package com.luminar.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.luminar.beans.StudentBean;

@Repository
public class StudentDaoImpl implements StudentDao{
	JdbcTemplate jdbc;

	public void setJdbc(JdbcTemplate jdbc) {
		this.jdbc=jdbc;
	}
	public void insertStudent(StudentBean student) {
		String sql="INSERT INTO students(student_name,student_mark) VALUES(?,?)";
		jdbc.update(sql,student.getStuName(),student.getStuMark());
		
	}
	
	
	public int updateStudentRecord(StudentBean student) {
		String sql="UPDATE students SET student_name=?,student_mark=? WHERE student_id=?";
		return jdbc.update(sql,student.getStuName(),student.getStuMark(),student.getStuId());
		
	}
	
	
	public int removeStudentById(int id) {
		String sql="DELETE FROM students WHERE student_id=?";
		return jdbc.update(sql,id);
	}
	
	
	public List<StudentBean> fetchAllStudents() {
		String sql="SELECT student_id,student_name,student_mark FROM students";
		return jdbc.query(sql, (rs, rowNum)->{
			StudentBean s=new StudentBean();
			s.setStuId(rs.getInt("student_id"));
	        s.setStuName(rs.getString("student_name"));
	        s.setStuMark(rs.getFloat("student_mark"));
	        return s;
			
		});
	}
	
	
	public Optional<StudentBean> fetchStudentsById(int id) {
		String sql="SELECT * FROM students WHERE student_id=?";
		
		List<StudentBean> list=jdbc.query(sql, (rs,rowNum)->{
			StudentBean s=new StudentBean();
			s.setStuId(rs.getInt("student_id"));
	        s.setStuName(rs.getString("student_name"));
	        s.setStuMark(rs.getFloat("student_mark"));
			return s;
		},id);
		return list.stream().findFirst();
	}
	
	// queryForObject( sql, new Object[]{id}, rowMapper)->deprecated in recent
		// Spring versions (Spring 5.3+).
		// public StudentBean fetchStudentById(int id) {
		// String sql = "select  from students where id=?";
		// return template.queryForObject(sql, new Object[] { id },
		// new BeanPropertyRowMapper<StudentBean>(StudentBean.class));
		// }

		// use below method ( not recommended
//		/
//		  @Override public StudentBean fetchStudentById(int id) { 
//		  String sql = "SELECT id, name, mark FROM students WHERE id = ?";
//		  return template.queryForObject(sql, (rs, rowNum) -> { StudentBean s = new
//		  StudentBean(); s.setId(rs.getInt("id")); s.setName(rs.getString("name"));
//		  s.setMark(rs.getFloat("mark")); return s; }, id); }
//		 /

//		/
//		  public StudentBean fetchStudentDetailById(int id) { String sql
//		  ="select  from  students where id = ?"; return jdbc.queryObject(id); }
//		 /
		// public Optional<StudentBean> fetchStudentById(int id) {
		// ....
		// return list.stream().findFirst();//Get the first element from the list, if it
		// exists, otherwise return empty.

//		/
//		  1. get query result into a list (List<StudentBean> list =template.query(....
//		  2. list.stream() -> Converts the list into a Stream to apply steam () 3.
//		  findFirst() ->returns the first element in the stream . return type is
//		  Optional<StudentBean> 4. If list has data -> Optional.of(student) If list is
//		  empty ->Optional.empty()
//		 /
}
