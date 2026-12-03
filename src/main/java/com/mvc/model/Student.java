package com.mvc.model;

public class Student {
	private int student_id;
	private String student_name;
	private String student_email;
	private String phone_number;
	private String course_name;
	private String course_duration;
	private String mode;
	
	public Student() {
		super();
	}
	public Student(String student_name, String student_email, String phone_number, String course_name,
			String course_duration, String mode) {
		super();
		this.student_name = student_name;
		this.student_email = student_email;
		this.phone_number = phone_number;
		this.course_name = course_name;
		this.course_duration = course_duration;
		this.mode = mode;
	}
	public int getStudent_id() {
		return student_id;
	}
	public void setStudent_id(int student_id) {
		this.student_id = student_id;
	}
	public String getStudent_name() {
		return student_name;
	}
	public void setStudent_name(String student_name) {
		this.student_name = student_name;
	}
	public String getStudent_email() {
		return student_email;
	}
	public void setStudent_email(String student_email) {
		this.student_email = student_email;
	}
	public String getPhone_number() {
		return phone_number;
	}
	public void setPhone_number(String phone_number) {
		this.phone_number = phone_number;
	}
	public String getCourse_name() {
		return course_name;
	}
	public void setCourse_name(String course_name) {
		this.course_name = course_name;
	}
	public String getCourse_duration() {
		return course_duration;
	}
	public void setCourse_duration(String course_duration) {
		this.course_duration = course_duration;
	}
	public String getMode() {
		return mode;
	}
	public void setMode(String mode) {
		this.mode = mode;
	}
	
}
