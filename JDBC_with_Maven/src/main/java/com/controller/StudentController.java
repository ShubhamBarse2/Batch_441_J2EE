package com.controller;

import java.util.Scanner;

import com.pojo.Student;
import com.service.StudentService;

public class StudentController {

//	"/register"
	public void insertData() throws Exception {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter ur ID");
		int id = sc.nextInt();
		sc.nextLine();
		System.out.println("Enter ur name");
		String name = sc.nextLine();

		System.out.println("Enter ur city");
		String city = sc.nextLine();

		Student std = new Student(id, name, city);

		StudentService ss = new StudentService();
		ss.insertData(std);
		System.out.println(std);

	}

	public static void main(String[] args) throws Exception {
		StudentController sc = new StudentController();
		sc.insertData();
	}

}
