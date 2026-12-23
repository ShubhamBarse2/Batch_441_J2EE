package com.tka;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import jakarta.security.auth.message.callback.PrivateKeyCallback.Request;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/login")
public class EmpLogin extends HttpServlet {

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		String email = req.getParameter("email");
		String pass = req.getParameter("password");

		PrintWriter out = resp.getWriter();
		resp.setContentType("text/html");
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/batch441", "root", "root");
			PreparedStatement ps = con.prepareStatement("Select * from employee where email = ? and password = ?");
			ps.setString(1, email);
			ps.setString(2, pass);

			ResultSet rs = ps.executeQuery();

			if (rs.next()) {
//				out.println("Login successfully ...!");
//				HttpSession session = req.getSession();
//				session.setAttribute("employeeId", rs.getInt(1));
//				session.setAttribute("fname", rs.getString(2));
//				session.setAttribute("city", rs.getString(3));
//				session.setAttribute("salary", rs.getString(4));
//				session.setAttribute("email", rs.getString(5));
//				session.setAttribute("mobile", rs.getLong(7));
//				RequestDispatcher rd = req.getRequestDispatcher("profile.jsp");
//				rd.include(req, resp);
				
//				resp.sendRedirect("https://www.amazon.com/");
				
				

			} else {
				out.println("Invalid Credentials  ...!");
				RequestDispatcher rd = req.getRequestDispatcher("login.html");
				rd.include(req, resp);
			}

		} catch (Exception e) {

		}
	}
}
