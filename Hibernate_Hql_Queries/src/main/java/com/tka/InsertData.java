package com.tka;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.MutationQuery;
import org.hibernate.query.Query;

public class InsertData {

	public static void main(String[] args) {

		Configuration cfg = new Configuration();
		cfg.configure("hibernate.cfg.xml");
		cfg.addAnnotatedClass(Employee.class);

		SessionFactory sf = cfg.buildSessionFactory();
		Session ss = sf.openSession();
		Transaction tr = ss.beginTransaction();

//		String hqlQuery = "insert into employee(empId,city,exp,name)values(:empId,:city,:exp,:name)";
//		Query<Employee> query = ss.createNativeQuery(hqlQuery);
//		query.setParameter("exp", 2);
//		query.setParameter("name", "nagesh");
//		query.setParameter("city", "NSK");
//		query.setParameter("empId", 121);
//		query.executeUpdate();

		String hqlQuery = "insert into Employee(empId,city,exp,name)values(:empId,:city,:exp,:name)";
		MutationQuery query = ss.createMutationQuery(hqlQuery);
		query.setParameter("exp", 2);
		query.setParameter("name", "nagesh");
		query.setParameter("city", "NSK");
		query.setParameter("empId", 120);
		query.executeUpdate();

		System.out.println("Inserted ... !");
		tr.commit();
		ss.close();

	}
}
