package com;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MyController {
	@GetMapping(value="/trainer")
	public String gettrainer() {
		return "Message from Trainer";
	}
	@GetMapping(value="/student")
	public String getstudent() {
		return "Message from Student";
	}
	@GetMapping(value="/manager")
	public  String getmanager() {
		return "Message from Manager";
		
	}

}
//88e472cd-0010-4973-8e7b-44671b789a01