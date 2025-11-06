package com.sprintweek.flightsapi.dto;
import java.util.List;
public record PassengerAircraftDTO(Long passengerId, String name, List<String> aircraftTypes) {}
