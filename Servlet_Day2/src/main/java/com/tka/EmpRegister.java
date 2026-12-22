package com.tka;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/register")
public class EmpRegister extends HttpServlet {

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		String id = req.getParameter("employeeId");
		int empId = Integer.parseInt(id);

		String name = req.getParameter("name");
		String city = req.getParameter("city");
		String salary = req.getParameter("salary");
		String email = req.getParameter("email");
		String pass = req.getParameter("password");

		String mobNo = req.getParameter("mobile");
		long mobNum = Long.parseLong(mobNo);

		PrintWriter out = resp.getWriter();
//
//		out.println(empId);
//		out.println(name);
//		out.println(city);
//		out.println(salary);
//		out.println(email);
//		out.println(pass);
//		out.println(mobNum);

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/batch441", "root", "root");
			PreparedStatement ps = con.prepareStatement(
					"INSERT INTO employee (employeeId, name, city, salary, email, password, mobile) VALUES (?, ?, ?, ?, ?, ?, ?)");
			ps.setInt(1, empId);
			ps.setString(2, name);
			ps.setString(3, city);
			ps.setString(4, salary);
			ps.setString(5, email);
			ps.setString(6, pass);
			ps.setLong(7, mobNum);

			int checked = ps.executeUpdate();

			if (checked > 0) {
				out.println("<h1 style = 'Color:green'> Registrastion succeessfully ... !</h1>");
				RequestDispatcher rd = req.getRequestDispatcher("login.html");
				rd.include(req, resp);

			} else {
				out.println(" <h1 style = 'Color:red'> Not Register... !</h1>");
			}
		} catch (Exception e) {

		}

	}

}
