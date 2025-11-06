package com.sprintweek.flightsapi.model;

import jakarta.persistence.*;
import java.util.*;

@Entity
public class Aircraft {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String type;
    private String airlineName;
    private Integer numberOfPassengers;

    @ManyToMany
    @JoinTable(name = "aircraft_airport",
        joinColumns = @JoinColumn(name = "aircraft_id"),
        inverseJoinColumns = @JoinColumn(name = "airport_id"))
    private Set<Airport> airports = new HashSet<>();

    @ManyToMany(mappedBy = "aircraft")
    private Set<Passenger> passengers = new HashSet<>();

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public String getAirlineName() { return airlineName; }
    public void setAirlineName(String airlineName) { this.airlineName = airlineName; }
    public Integer getNumberOfPassengers() { return numberOfPassengers; }
    public void setNumberOfPassengers(Integer numberOfPassengers) { this.numberOfPassengers = numberOfPassengers; }
    public Set<Airport> getAirports() { return airports; }
    public Set<Passenger> getPassengers() { return passengers; }
}
