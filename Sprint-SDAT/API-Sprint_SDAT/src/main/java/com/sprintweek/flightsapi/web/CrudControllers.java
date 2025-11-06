package com.sprintweek.flightsapi.web;

import com.sprintweek.flightsapi.model.*;
import com.sprintweek.flightsapi.repo.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
public class CrudControllers {
    private final CityRepository cities; private final AirportRepository airports;
    private final PassengerRepository passengers; private final AircraftRepository aircraft;
    public CrudControllers(CityRepository c, AirportRepository a, PassengerRepository p, AircraftRepository f) {
        this.cities=c; this.airports=a; this.passengers=p; this.aircraft=f;
    }

    @GetMapping("/cities") public List<City> getCities(){return cities.findAll();}
    @PostMapping("/cities") public City addCity(@RequestBody City c){return cities.save(c);}
    @PutMapping("/cities/{id}") public ResponseEntity<City> updCity(@PathVariable Long id, @RequestBody City c){
        return cities.findById(id).map(x->{c.setId(id); return ResponseEntity.ok(cities.save(c));})
                .orElse(ResponseEntity.notFound().build());
    }
    @DeleteMapping("/cities/{id}") public ResponseEntity<Void> delCity(@PathVariable Long id){
        if(!cities.existsById(id)) return ResponseEntity.notFound().build();
        cities.deleteById(id); return ResponseEntity.noContent().build();
    }

    @GetMapping("/airports") public List<Airport> getAirports(){return airports.findAll();}
    @PostMapping("/airports") public Airport addAirport(@RequestBody Airport a){return airports.save(a);}
    @PutMapping("/airports/{id}") public ResponseEntity<Airport> updAirport(@PathVariable Long id, @RequestBody Airport a){
        return airports.findById(id).map(x->{a.setId(id); return ResponseEntity.ok(airports.save(a));})
                .orElse(ResponseEntity.notFound().build());
    }
    @DeleteMapping("/airports/{id}") public ResponseEntity<Void> delAirport(@PathVariable Long id){
        if(!airports.existsById(id)) return ResponseEntity.notFound().build();
        airports.deleteById(id); return ResponseEntity.noContent().build();
    }

    @GetMapping("/passengers") public List<Passenger> getPassengers(){return passengers.findAll();}
    @PostMapping("/passengers") public Passenger addPassenger(@RequestBody Passenger p){return passengers.save(p);}
    @PutMapping("/passengers/{id}") public ResponseEntity<Passenger> updPassenger(@PathVariable Long id, @RequestBody Passenger p){
        return passengers.findById(id).map(x->{p.setId(id); return ResponseEntity.ok(passengers.save(p));})
                .orElse(ResponseEntity.notFound().build());
    }
    @DeleteMapping("/passengers/{id}") public ResponseEntity<Void> delPassenger(@PathVariable Long id){
        if(!passengers.existsById(id)) return ResponseEntity.notFound().build();
        passengers.deleteById(id); return ResponseEntity.noContent().build();
    }

    @GetMapping("/aircraft") public List<Aircraft> getAircraft(){return aircraft.findAll();}
    @PostMapping("/aircraft") public Aircraft addAircraft(@RequestBody Aircraft f){return aircraft.save(f);}
    @PutMapping("/aircraft/{id}") public ResponseEntity<Aircraft> updAircraft(@PathVariable Long id, @RequestBody Aircraft f){
        return aircraft.findById(id).map(x->{f.setId(id); return ResponseEntity.ok(aircraft.save(f));})
                .orElse(ResponseEntity.notFound().build());
    }
    @DeleteMapping("/aircraft/{id}") public ResponseEntity<Void> delAircraft(@PathVariable Long id){
        if(!aircraft.existsById(id)) return ResponseEntity.notFound().build();
        aircraft.deleteById(id); return ResponseEntity.noContent().build();
    }
}
