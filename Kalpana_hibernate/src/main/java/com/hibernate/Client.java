package com.hibernate;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.boot.Metadata;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import com.hibernate.entity.Employee;

public class Client {

	public static void main(String[] args) {
		Employee e = new Employee("kalpana","female",85435);
		Employee e1 = new Employee("kalpana","female",85435);
		//Configuration cfg = new Configuration().configure();
		//SessionFactory sf = new Configuration().configure().buildSessionFactory();
		//Session session = new Configuration().configure().buildSessionFactory().openSession();
		StandardServiceRegistry ssr =new StandardServiceRegistryBuilder().configure().build();
		Metadata meta=new MetadataSources(ssr).getMetadataBuilder().build();
		
		Session session = meta.buildSessionFactory().openSession();
		Transaction tx = session.beginTransaction();
		session.persist(e);
		session.persist(e1);
		tx.commit();

		
		
		
	
	}

}
