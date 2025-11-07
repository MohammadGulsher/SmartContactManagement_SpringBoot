package com.contact.HomeController;

import java.security.Principal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.ObjectUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.contact.Service.UserService;
import com.contact.model.User;

import jakarta.servlet.http.HttpSession;

@Controller
public class Homecontroller {
	
	@Autowired
	private UserService userService;
	
	

	@GetMapping("/base")
	public String base()
	{
		return "base";
	}
	@GetMapping("/index")
	public String ind()
	{
		return "index";
	}
	
	@GetMapping("/signup")
	public String sign()
	{
		return "signup";
	}
	
	//Register here!!
	@PostMapping("/register")
	public String usersave(@ModelAttribute User u,HttpSession session)
	{
		User u1=userService.saveUser(u);
		if(!ObjectUtils.isEmpty(u1))
		{
			session.setAttribute("succMsg", "Register is SuccessFully!!");
		}else
		{
			session.setAttribute("error", "Something is wrong!!");
		}
		return "redirect:/signup";
	}
	
	//Login page
	@GetMapping("/login")
	public String lo()
	{
		return "login";
	}
}







