package com.sprintweek.cli;

public class Main {
    private static final String BASE_URL = "http://localhost:8080";

    public static void main(String[] args) {
        FlightService svc = new FlightService(new ApiClient(BASE_URL));
        System.out.println("1) Airports in each city: " + svc.cityAirports());
        System.out.println("2) Aircraft per passenger: " + svc.passengerAircraft());
        System.out.println("3) Airports per aircraft: " + svc.aircraftAirports());
        System.out.println("4) Airports used by passengers: " + svc.passengerAirports());
    }
}
