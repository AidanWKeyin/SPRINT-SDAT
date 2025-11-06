package com.sprintweek.flightsapi.repo;

import com.sprintweek.flightsapi.model.City;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CityRepository extends JpaRepository<City, Long> {}
