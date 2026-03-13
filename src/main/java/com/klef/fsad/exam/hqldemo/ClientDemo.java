package com.klef.fsad.exam.hqldemo;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.MutationQuery;



public class ClientDemo {
	public static void main(String[] args) {
		ClientDemo c = new ClientDemo();
		//c.insert();
		c.update();
	}
	public void insert() {
		Configuration cfg = new Configuration();
		cfg.configure("hibernate.cfg.xml");

		SessionFactory sf = cfg.buildSessionFactory();

		Session session = sf.openSession();

		Restaurant r = new Restaurant();
		r.setId(102);
		r.setName("reeshma");
		r.setStatus(true);
		r.setDate("13-03-2026");

		Transaction t = session.beginTransaction();

		session.persist(r);  

		t.commit();

		System.out.println("Added Successfully");

		session.close();  
		sf.close();
	}
	public void update() {
		Configuration cfg = new Configuration();
		cfg.configure("hibernate.cfg.xml");

		SessionFactory sf = cfg.buildSessionFactory();
		Session session = sf.openSession();

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter ID:");
		int rid = sc.nextInt();
		System.out.println("Enter Name:");
		String rname = sc.next();
		System.out.println("Enter status:");
		Boolean rstatus = sc.nextBoolean();

		String hql = "update Restaurant set name=:v1, status=:v2 where id=:v3";

		Transaction t = session.beginTransaction();

		MutationQuery qry = session.createMutationQuery(hql);
		qry.setParameter("v1", rname);
		qry.setParameter("v2", rstatus);
		qry.setParameter("v3", rid);

		int n = qry.executeUpdate();

		t.commit();

		if(n>0) {
			System.out.println(n+" Products Updated successfully");
		}else {
			System.out.println("Product ID Not Found");
		}

		sc.close();
		session.close();
		sf.close();
	}
}
