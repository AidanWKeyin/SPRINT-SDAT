package com.sprintweek.cli;

import com.sprintweek.cli.dto.*;
import java.util.List;

public class FlightService {
    private final ApiClient api;
    public FlightService(ApiClient api){ this.api = api; }

    public List<CityAirportsDTO> cityAirports(){ return api.getList("/api/q/city-airports", CityAirportsDTO[].class); }
    public List<PassengerAircraftDTO> passengerAircraft(){ return api.getList("/api/q/passenger-aircraft", PassengerAircraftDTO[].class); }
    public List<AircraftAirportsDTO> aircraftAirports(){ return api.getList("/api/q/aircraft-airports", AircraftAirportsDTO[].class); }
    public List<PassengerAirportsDTO> passengerAirports(){ return api.getList("/api/q/passenger-airports", PassengerAirportsDTO[].class); }
}
