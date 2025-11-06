package com.sprintweek.flightsapi.repo;

import com.sprintweek.flightsapi.model.Passenger;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PassengerRepository extends JpaRepository<Passenger, Long> {}
