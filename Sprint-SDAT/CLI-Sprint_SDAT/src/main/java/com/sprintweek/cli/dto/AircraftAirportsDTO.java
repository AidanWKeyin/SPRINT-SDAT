package com.sprintweek.cli.dto;
import java.util.List;
public record AircraftAirportsDTO(Long aircraftId, String type, List<String> airportCodes) {}
