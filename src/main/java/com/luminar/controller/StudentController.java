package com.luminar.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.luminar.beans.StudentBean;
import com.luminar.service.StudentService;

@Controller
public class StudentController {
	
	@Autowired
	private StudentService studentService;
	
	@GetMapping("/student")
	public String showForm(Model model) {
		//create an empty StudentBean object
		//The JSP form uses this object to bind its fields
		model.addAttribute("stu", new StudentBean());
		//Return the view name
		//Spring resolves it to /WEB-INF/jsp/student.jsp.
		return "student";
		}
	@PostMapping("/save")
	public String save(@ModelAttribute("stu") StudentBean stud) {
		studentService.saveStudent(stud);
		return "redirect:/viewstudent";
		
	}
	
	@GetMapping("/viewstudent")
	public String viewstudent(Model model) {
		List<StudentBean> list=studentService.getStudentDetails();
		model.addAttribute("list",list);
		return "viewstudent";
		
	}
	
	@GetMapping("/editstudent/{id}")
	public String editstudent(@PathVariable int id,Model model) {
		//Read the ID from the URL
		//Ask the service to find that student
		//If found, add the object to the model and open the edit page
		//Otherwise,open the error page
		
		return studentService.getStudentDetailsById(id).map(student->{
			
			//Make the existing student available to the JSP
			model.addAttribute("stu", student);
			
			//Display the edit form
			return "updatestudent";
			
		}).orElse("error");
		
	}
	
	@RequestMapping(value="/deletestudent/{id}",method=RequestMethod.GET)
	public String deletestudent(@PathVariable int id) {
		
		//Delete the student whose ID appears in the URL
		studentService.deleteStudent(id);
		
		//Display the student list again
		return "redirect:/viewstudent";
	}
}
