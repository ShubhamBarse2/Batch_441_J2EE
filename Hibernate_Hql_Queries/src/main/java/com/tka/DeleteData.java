package com.tka;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.MutationQuery;

public class DeleteData {

	// delete from employee where id = 123

	public static void main(String[] args) {

		Configuration cfg = new Configuration();
		cfg.configure();
		cfg.addAnnotatedClass(Employee.class);

		SessionFactory sf = cfg.buildSessionFactory();
		Session ss = sf.openSession();
		Transaction tr = ss.beginTransaction();

		String hqlQuery = "delete from Employee where id =: id";
		MutationQuery query = ss.createMutationQuery(hqlQuery);
		query.setParameter("id", 124);
		query.executeUpdate();

		System.out.println("deleted ");

		tr.commit();
		ss.close();

	}

}
