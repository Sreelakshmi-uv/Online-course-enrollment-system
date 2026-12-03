package com.mvc.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.mvc.model.Student;

public class StudentDao {
	public boolean savestudent(Student student) throws SQLException {
		String sql="INSERT INTO student(student_name,student_email,phone_number,course_name,course_duration,mode)"+
					"VALUES(?,?,?,?,?,?)";
		Connection conn=DBConnection.getConnection();
		PreparedStatement psmt=conn.prepareStatement(sql);
		psmt.setString(1, student.getStudent_name());
		psmt.setString(2, student.getStudent_email());
		psmt.setString(3, student.getPhone_number());
		psmt.setString(4, student.getCourse_name());
		psmt.setString(5, student.getCourse_duration());
		psmt.setString(6, student.getMode());
		int rows=psmt.executeUpdate();
		if(rows>1) {
			return true;
		}
		return false;
	}
	public List<Student> getStudents() throws SQLException{
		String sql="SELECT * FROM student";
		List<Student> list=new ArrayList<>();
		Connection conn=DBConnection.getConnection();
		PreparedStatement pstmt=conn.prepareStatement(sql);
		ResultSet rs=pstmt.executeQuery();
		while(rs.next()) {
			Student student=new Student();
			student.setStudent_id(rs.getInt(1));
			student.setStudent_name(rs.getString(2));
			student.setStudent_email(rs.getString(3));
			student.setPhone_number(rs.getString(4));
			student.setCourse_name(rs.getString(5));
			student.setCourse_duration(rs.getString(6));
			student.setMode(rs.getString(7));
			list.add(student);
		}
		return list;
	}
}
