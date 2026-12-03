<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
 
  <%@ taglib uri="http://www.springframework.org/tags/form"
  prefix="form" %>
  <%@ taglib uri="http://java.sun.com/jsp/jstl/core"
  prefix="c" %>
  
  <h1>Add new Student</h1>
  <form:form method="post"
           action="${pageContext.request.contextPath}/save"
           modelAttribute="stu">
  			
  	<table>
  		<tr>
  			<td>Name:</td>
  			<td><form:input path="stuName"/></td>
  		</tr>
  		<tr>
  			<td>Mark:</td>
  			<td><form:input path="stuMark"/></td>
  		</tr>
  		<tr>
  			<td></td>
  			<td><input type="submit" value="Save"/></td>
  		</tr>
  	
  	</table>		
  	</form:form>
