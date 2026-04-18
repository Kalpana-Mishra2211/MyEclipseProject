package com.dao;

import org.springframework.stereotype.Repository;

import com.Model.Reservation;
import jakarta.annotation.PreDestroy;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.SessionFactory;


@Repository
public class ReservationDaoImp implements ReservationDao {
 
	private SessionFactory sessionFactory;
	
	Session session;
	
	public void setSessionFactory(SessionFactory sessionFactory) {
		this.sessionFactory=sessionFactory;
	}
	
	
	
	@PreDestroy
	public void destroy() {
		System.out.println("working destroy method");
		session.close();
	}
	
	public void addReservation(Reservation r) {
		Session session=this.sessionFactory.openSession();
		session.persist(r);
		session.beginTransaction().commit();
		System.out.print("Done");
	}
	
	 @SuppressWarnings("unchecked")
	public List<Reservation> listAll(){
		 Session session = this.sessionFactory.getCurrentSession();
			@SuppressWarnings("deprecation")
			List<Reservation> personsList = session.createQuery("from Reservation").list();
			return personsList;
	 }
	
	public Reservation getReservationById(int id) {
		Session session=this.sessionFactory.openSession();
		Reservation rev=session.get(Reservation.class, id);
		session.beginTransaction().commit();
		return rev;
	}
	
	public void deleteReservationById(int id) {
		Session session=this.sessionFactory.openSession();
		Reservation rev=session.get(Reservation.class, id);		
		session.remove(rev);
		session.beginTransaction().commit();
		}
	
	
	@SuppressWarnings("deprecation")
	public void updateReservation(Reservation r){
		Session session =this.sessionFactory.openSession();
		session.update(r);

		session.beginTransaction().commit();
	}
}
