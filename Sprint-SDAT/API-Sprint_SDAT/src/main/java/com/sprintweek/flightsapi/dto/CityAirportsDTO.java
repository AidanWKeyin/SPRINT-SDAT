package com.sprintweek.flightsapi.dto;
import java.util.List;
public record CityAirportsDTO(Long cityId, String cityName, List<String> airportCodes) {}
