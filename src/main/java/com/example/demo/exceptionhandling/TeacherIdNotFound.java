//custom exception class
package com.example.demo.exceptionhandling;

public class TeacherIdNotFound extends Exception
{
	private String message;
	public TeacherIdNotFound(String message)
	{
		this.message = message;
	}
	public String GetMessage()
	{
		return message;
	}
}
