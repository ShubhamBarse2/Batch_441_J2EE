package com.controller;

import java.util.Scanner;

import com.entity.Employee;
import com.service.EmployeeService;

public class EmployeeController {

	public static void main(String[] args) {

		EmployeeService es = new EmployeeService();

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter ur id");
		int id = sc.nextInt();
		sc.nextLine();
		System.out.println("Enter ur name");
		String name = sc.nextLine();
		System.out.println("Enter ur city");
		String city = sc.nextLine();
		System.out.println("Enter ur exp");
		int exp = sc.nextInt();

		Employee e = new Employee(id, name, city, exp);

		es.insertData(e);

	}
}
