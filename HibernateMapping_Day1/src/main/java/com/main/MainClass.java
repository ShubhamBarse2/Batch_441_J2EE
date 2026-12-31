package com.main;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.tka.Mobile;
import com.tka.User;

public class MainClass {

	public static void main(String[] args) {

		Configuration cfg = new Configuration();
		cfg.configure();
		cfg.addAnnotatedClass(Mobile.class);
		cfg.addAnnotatedClass(User.class);

		SessionFactory sf = cfg.buildSessionFactory();
		Session ss = sf.openSession();
		Transaction tr = ss.beginTransaction();

		Mobile mobile = new Mobile(1002, "vivo", "ASDFGHJKJH", "512GB");
		ss.persist(mobile);

		User user = new User(3, "Ram", "ram@gmail.com", "NSK", mobile);
		ss.persist(user);
		tr.commit();
		ss.close();

		System.out.println("inserted ...");

	}

}
