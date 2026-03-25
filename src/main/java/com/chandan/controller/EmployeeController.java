package com.chandan.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.client.RestTemplate;

import com.chandan.model.CaptchaResponse;
import com.chandan.model.Employee;
import com.chandan.service.IEmployeeService;

@Controller
@RequestMapping("/employee")
public class EmployeeController {

	@Autowired
	private IEmployeeService employeeService;
	
	@Autowired
	private RestTemplate rt;
	
	//show register page
	
	@GetMapping("/register")
	public String showReg(Model model) { 
		
		model.addAttribute("employee", new Employee());
		return "EmpReg";
		
	}
	
	@PostMapping("/save")
	public String saveEmp(@ModelAttribute Employee e,@RequestParam("g-recaptcha-response") String captcha, Model model) { 
		
		
		String url = "https://www.google.com/recaptcha/api/siteverify";
		String params = "?secret=6LcAk5YsAAAAAMmrXR9HY5Q_S1a4jKx3eZwvKhrp&response="+captcha;
		
	//	RestTemplate rt = new RestTemplate();
	 CaptchaResponse cr= 	rt.postForObject(url+params,null,CaptchaResponse.class);
	 
	 if(cr.isSuccess()) {
		 
		  Integer id = employeeService.createEmployee(e);
		   
		   model.addAttribute("message", "emp saved"+id);
		   model.addAttribute("employee", new Employee());
	 }else { 
		 
		   model.addAttribute("message", "please validate captcha");
	 }
		
		 
		
		return "EmpReg";
	}
	
	@GetMapping("/fetchall")
	public String fetchAll(Model model) {
		
		List<Employee> lus = employeeService.getAllEmployees();
		
		model.addAttribute("list", lus);
		
		return "EmpData";
		
		
		
	}
}
