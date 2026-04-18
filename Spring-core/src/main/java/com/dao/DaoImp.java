package com.dao;


import org.hibernate.Session;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import com.spring.student.Teacher;

import org.hibernate.SessionFactory;

@Component("daoimp")
//@Repository("daoimp")
public class DaoImp implements Dao {
	

	private SessionFactory sessionFactory;
	
	@Autowired
	@Qualifier(value="sessionFactory")
	public void setSessionFactory(SessionFactory sessionFactory) {
		this.sessionFactory = sessionFactory;
	}

	
	
	public void addData(Teacher teacher) {
	Session session = this.sessionFactory.openSession();
	session.persist(teacher);
	session.beginTransaction().commit();
	System.out.print("Done");
	}
	
	public void removeData(Teacher teacher) {
		Session session = sessionFactory.openSession();
		session.remove(teacher);
		session.beginTransaction().commit();
		System.out.print("Done");
	}
}
	
