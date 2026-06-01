package com.web.application.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/greeting")
public class Controller {

	@GetMapping("/n")
	public String greeting(){
		
		return "Hello World";
	}
	
	@GetMapping("/{name}")
	public String greetingByName(@PathVariable String name) {
		
		return "Hello " + name;
		
	}
}
