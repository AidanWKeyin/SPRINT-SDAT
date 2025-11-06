package com.sprintweek.flightsapi.repo;

import com.sprintweek.flightsapi.model.Aircraft;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AircraftRepository extends JpaRepository<Aircraft, Long> {}
