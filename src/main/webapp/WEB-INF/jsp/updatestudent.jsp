<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
    <%@ taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<h1>Edit Student</h1>
<form:form method="post"
	action="${pageContext.request.contextPath}/updatestudent"
	modelAttribute="stu">
	<table>
		<tr>
			<td></td>
			<td><form:hidden path="stuId"/></td>
		</tr>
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
			<td><input type="submit" value="Edit Save"/></td>
		</tr>
	</table>


</form:form>


