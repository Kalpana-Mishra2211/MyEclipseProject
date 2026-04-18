package com.service;

import java.util.List;

import com.Model.Reservation;

public interface ReservationService {

	public void addReservation(Reservation r);
	public Reservation getReservationById(int id);
	public void deleteReservationById(int id);
	public void updateReservation(Reservation r);

	public List<Reservation> listAll() ;
}
