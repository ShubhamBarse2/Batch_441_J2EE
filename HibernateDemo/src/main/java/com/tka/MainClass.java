package com.tka;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class MainClass {

	public static void main(String[] args) {

		Configuration cfg = new Configuration();
		cfg.configure("hibernate.cfg.xml");
		cfg.addAnnotatedClass(Employee.class);

		SessionFactory sf = cfg.buildSessionFactory();
		Session ss = sf.openSession();
		Transaction tr = ss.beginTransaction();

		Employee e = new Employee();

		e.setEmpId(124);
		e.setName("Shaym");
		e.setCity("NSK");
		e.setExp(3);

//		ss.save(e);
		ss.persist(e);

		System.out.println("Inserted ... !");
		tr.commit();
		ss.close();

	}
}
