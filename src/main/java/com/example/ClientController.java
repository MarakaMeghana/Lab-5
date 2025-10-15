package com.example;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class ClientController {
	@GetMapping("/")
	public String home()
	{
		return "Home";
		
	}
	@GetMapping("/demo")
	public String demo()
	{
		return "Demo";
		
	}

}
