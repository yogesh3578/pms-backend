package com.jts.booking.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jts.booking.entity.Property;
import com.jts.booking.entity.User;

public interface PropertyRepository extends JpaRepository<Property, Long> {

//	List<Property> findByUserId(Integer userId);
//	List<Property> findByUser(User user);
}
