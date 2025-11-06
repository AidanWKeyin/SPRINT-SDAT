package com.sprintweek.flightsapi.web;

import com.sprintweek.flightsapi.dto.*;
import com.sprintweek.flightsapi.model.*;
import com.sprintweek.flightsapi.repo.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/q")
public class QueryController {
    private final CityRepository cities; private final AirportRepository airports;
    private final PassengerRepository passengers; private final AircraftRepository aircraft;
    public QueryController(CityRepository c, AirportRepository a, PassengerRepository p, AircraftRepository f) {
        this.cities=c; this.airports=a; this.passengers=p; this.aircraft=f;
    }

    @GetMapping("/city-airports")
    public List<CityAirportsDTO> cityAirports(){
        return cities.findAll().stream().map(c -> new CityAirportsDTO(
            c.getId(), c.getName(), c.getAirports().stream().map(Airport::getCode).sorted().toList()
        )).toList();
    }

    @GetMapping("/passenger-aircraft")
    public List<PassengerAircraftDTO> passengerAircraft(){
        return passengers.findAll().stream().map(p -> new PassengerAircraftDTO(
            p.getId(), p.getFirstName()+" "+p.getLastName(), p.getAircraft().stream().map(Aircraft::getType).sorted().toList()
        )).toList();
    }

    @GetMapping("/aircraft-airports")
    public List<AircraftAirportsDTO> aircraftAirports(){
        return aircraft.findAll().stream().map(a -> new AircraftAirportsDTO(
            a.getId(), a.getType(), a.getAirports().stream().map(Airport::getCode).sorted().toList()
        )).toList();
    }

    @GetMapping("/passenger-airports")
    public List<PassengerAirportsDTO> passengerAirports(){
        return passengers.findAll().stream().map(p -> new PassengerAirportsDTO(
            p.getId(), p.getFirstName()+" "+p.getLastName(), p.getAircraft().stream()
                .flatMap(ac -> ac.getAirports().stream()).map(Airport::getCode).distinct().sorted().toList()
        )).toList();
    }
}
