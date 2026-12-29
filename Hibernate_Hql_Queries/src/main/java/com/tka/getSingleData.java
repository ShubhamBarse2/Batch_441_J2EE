package com.tka;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class getSingleData {

	public static void main(String[] args) {

		Configuration cfg = new Configuration();
		cfg.configure();
		cfg.addAnnotatedClass(Employee.class);

		SessionFactory sf = cfg.buildSessionFactory();
		Session ss = sf.openSession();
		Transaction tr = ss.beginTransaction();

		// SELECT * from employee where id = 123
		String hqlQuery = "from Employee where id =: id";
		Query<Employee> query = ss.createQuery(hqlQuery);
		int id = 124;
		query.setParameter("id", id);
		Employee emp = query.getSingleResult();
		System.out.println(emp);
		tr.commit();
		ss.close();

	}

}
