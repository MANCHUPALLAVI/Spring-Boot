package com.example.demo.response;

import java.time.LocalDateTime;

import com.example.demo.entity.Teacher;

public class ResponseStructure<Teacher>
{
	private int StatusCode;
	private String Msg;
	private Teacher data;
	private LocalDateTime DateTime;
	public int getStatusCode() {
		return StatusCode;
	}
	public void setStatusCode(int statusCode) {
		StatusCode = statusCode;
	}
	public String getMsg() {
		return Msg;
	}
	public void setMsg(String msg) {
		Msg = msg;
	}
	public Teacher getData() {
		return data;
	}
	public void setData(Teacher data) {
		this.data = data;
	}
	public LocalDateTime getDateTime() {
		return DateTime;
	}
	public void setDateTime(LocalDateTime dateTime) {
		DateTime = dateTime;
	}
}
