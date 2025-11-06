package com.sprintweek.cli.dto;
import java.util.List;
public record PassengerAirportsDTO(Long passengerId, String name, List<String> airportCodes) {}
