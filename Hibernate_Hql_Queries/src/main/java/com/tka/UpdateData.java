package com.tka;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.MutationQuery;

public class UpdateData {

	public static void main(String[] args) {

		Configuration cfg = new Configuration();
		cfg.configure();
		cfg.addAnnotatedClass(Employee.class);

		SessionFactory sf = cfg.buildSessionFactory();
		Session ss = sf.openSession();
		Transaction tr = ss.beginTransaction();

		String hqlQuery = "update Employee set city =: city where id =: id";
		MutationQuery query = ss.createMutationQuery(hqlQuery);
		query.setParameter("city", "NSK");
		query.setParameter("id", 125);
		query.executeUpdate();

		tr.commit();
		ss.close();

		System.out.println("updated ... ! ");

	}
}
