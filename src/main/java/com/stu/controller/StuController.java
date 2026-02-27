package com.stu.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.stu.model.Stu;
import com.stu.service.StuService;

import jakarta.servlet.http.HttpSession;

@Controller
public class StuController {
	@Autowired
	private StuService service;
	
	//load login page
	@GetMapping("/")
	public String loginPage() {
		return "login";
	}
	
	//load registration page
	@GetMapping("/register")
	public String registerPage(Model model) {
		model.addAttribute("stu", new Stu());
		return "register";
	}
	
	//save registration data
	@PostMapping("/register")
	public String registerStu(@ModelAttribute Stu e) {
		service.register(e);
		return "redirect:/";
	}
	
	//login logic
	@PostMapping("/login")
	public String loginStu(@RequestParam String email,
			@RequestParam String password, 
			HttpSession session, 
			Model model) {
		//validate user from db
		Stu e = service.login(email, password);
		if(e != null) {
			session.setAttribute("stuLogged", e);
			return "redirect:/dashboard";
		} else {
			//login failed
			model.addAttribute("error","invalid email or password");
			return "login";
		}
	}
	
	//dashboard
	@GetMapping("/dashboard")
	public String dashboard(HttpSession session, Model model) {
		Stu e = (Stu)session.getAttribute("stuLogged");
		if(e == null) {
			return "redirect:/";
		} 
		model.addAttribute("stu",e);
		return "dashboard";
	}
	
	//logout
	@GetMapping("/logout")
	public String logout(HttpSession session) {
		session.invalidate();
		return "redirect:/";
	}
}
