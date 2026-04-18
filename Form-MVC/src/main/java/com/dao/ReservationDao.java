package com.dao;

import java.util.List;

import com.Model.Reservation;

public interface ReservationDao {
   
	public void addReservation(Reservation r);
	
	public Reservation getReservationById(int id);
	
	public void deleteReservationById(int id);
	
	public void updateReservation(Reservation r);
	
    public List<Reservation> listAll() ;
   
	
	
}
