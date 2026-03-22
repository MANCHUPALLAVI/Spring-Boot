//Global Exception Handling

package com.example.demo.exceptionhandling;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
@RestControllerAdvice
public class GlobalExceptionHandling 
{
	@ExceptionHandler
	public String handleArithematic(ArithmeticException e)
	{
		return "Arithematic Handled!!";
	}

	@ExceptionHandler
	public String handleteacherException(TeacherIdNotFound found)
	{
		//return found.GetMessage();
		String str = found.GetMessage();
		return "Teacher Exception Handled!";
	}
}
