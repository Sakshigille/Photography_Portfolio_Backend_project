package com.pravin.studio.model.PhotoGraphy.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pravin.studio.model.PhotoGraphy.entity.Booking;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long>{
	

}
