package com.service;

import java.util.List;

import com.Model.Reservation;
import com.dao.ReservationDao;

import jakarta.transaction.Transactional;

public class ReservationServiceImp implements ReservationService{

	private ReservationDao reservationdao;

	@Transactional
	public void setReservationdao(ReservationDao reservationdao) {
		this.reservationdao = reservationdao;
	}
	@Transactional
public void addReservation(Reservation r) {
		this.reservationdao.addReservation(r);
		
	}

@Transactional
public Reservation getReservationById(int id) {
//	Reservation rev=this.reservationdao.getReservationById(id);
//	return rev;
	return this.reservationdao.getReservationById(id);
}

@Transactional
public List<Reservation> listAll() {
	return this.reservationdao.listAll();
}

public void deleteReservationById(int id) {
	this.reservationdao.deleteReservationById(id);
}

public void updateReservation(Reservation r) {
	this.reservationdao.updateReservation(r);
}



}
