package com.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class HomeController {
//requst handler methods
	@RequestMapping(path="/")
	public String getIndexPage(){
		return "index";
		
	}
	@RequestMapping(path="/login")
	public String getLoginpage(){
		return "login";
		
	}
	@RequestMapping(path="/register")
	public String geRegisterpage(){
		return "register";
		
	}
	
}
