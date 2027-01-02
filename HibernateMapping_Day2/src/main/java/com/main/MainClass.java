package com.main;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.tka.Department;
import com.tka.Employee;

public class MainClass {

	public static void main(String[] args) {

		Configuration cfg = new Configuration();
		cfg.configure();
		cfg.addAnnotatedClass(Department.class);
		cfg.addAnnotatedClass(Employee.class);

		SessionFactory sf = cfg.buildSessionFactory();
		Session ss = sf.openSession();
		Transaction tr = ss.beginTransaction();

		Department d = new Department();
		d.setDeptName("HR");

		Employee emp1 = new Employee();
		emp1.setEmpId(1001);
		emp1.setEmpName("ram");
		emp1.setSalary("5LPA");
		emp1.setAge(34);
		emp1.setCity("Thane");
		emp1.setDept(d);

		Employee emp2 = new Employee();
		emp2.setEmpId(1002);
		emp2.setEmpName("Shyam");
		emp2.setSalary("7LPA");
		emp2.setAge(17);
		emp2.setCity("NSK");
		emp2.setDept(d);

		Employee emp3 = new Employee();
		emp3.setEmpId(1003);
		emp3.setEmpName("om");
		emp3.setSalary("4LPA");
		emp3.setAge(45);
//		emp3.setCity(null);
		emp3.setDept(d);

		List<Employee> list = new ArrayList<Employee>();
		list.add(emp1);
		list.add(emp2);
		list.add(emp3);

		d.setEmp(list);

		ss.persist(d);
		ss.persist(emp1);
		ss.persist(emp2);
		ss.persist(emp3);

		tr.commit();
		ss.close();

		System.out.println("inserted ...");

	}

}
