<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
   <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

 <h1>Students List</h1>
 <table border="2" width="70%" cellpadding="2">
 	<tr>
 		<th>Id</th>
 		<th>Name</th>
 		<th>Mark</th>
 		<th>Edit</th>
 		<th>Delete</th>
 	</tr>
 	<c:forEach var="st" items="${list}">
 	<tr>
 	
 	<td>${st.stuId}</td>
 	<td>${st.stuName}</td>
 	<td>${st.stuMark}</td>
 	<td><a href="editstudent/${st.stuId}">Edit</a> </td>
 	<td><a href="deletestudent/${st.stuId}">Delete</a> </td>
 	</tr>
 	</c:forEach>
 	
 </table>
 <br/>
 <a href="student">Add new Student</a>