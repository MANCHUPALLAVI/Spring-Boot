//Global Exception Handling

package com.example.demo.restcontroller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/student")
public class StudentController 
{
	@GetMapping("/home")
	public String home()
	{
		int i = 1/0;
		return "Exception Handled!!";
	}
}
