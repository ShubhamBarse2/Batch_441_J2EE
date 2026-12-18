package com.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import com.pojo.Student;

public class StudentDao {

	public void insertData(Student std) throws Exception {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection c = DriverManager.getConnection("jdbc:mysql://localhost:3306/batch1343", "root", "root");
		PreparedStatement ps = c.prepareStatement("insert into student(id,name,city)values(?,?,?)");
		ps.setInt(1, std.getId());
		ps.setString(2, std.getName());
		ps.setString(3, std.getCity());
		int checked = ps.executeUpdate();
		if (checked > 0) {
			System.out.println("Inserted ... !");
		} else {
			System.out.println("Fail ");
		}
//		c.commit();
		c.close();
	}

}
