package com.sprintweek.flightsapi.model;

import jakarta.persistence.*;
import java.util.*;

@Entity
public class Airport {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    @Column(unique = true)
    private String code;

    @ManyToOne(optional = false)
    private City city;

    @ManyToMany(mappedBy = "airports")
    private Set<Aircraft> aircraft = new HashSet<>();

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    public City getCity() { return city; }
    public void setCity(City city) { this.city = city; }
    public Set<Aircraft> getAircraft() { return aircraft; }
}
