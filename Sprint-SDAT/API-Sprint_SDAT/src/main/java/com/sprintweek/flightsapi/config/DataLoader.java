package com.sprintweek.flightsapi.config;

import com.sprintweek.flightsapi.model.*;
import com.sprintweek.flightsapi.repo.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataLoader {
    @Bean CommandLineRunner seed(
            CityRepository cities, AirportRepository airports,
            PassengerRepository passengers, AircraftRepository aircraft) {
        return args -> {
            if (cities.count() > 0) return;

            City stJohns = new City(); stJohns.setName("St. John's"); stJohns.setState("NL"); stJohns.setPopulation(110000);
            City toronto = new City(); toronto.setName("Toronto"); toronto.setState("ON"); toronto.setPopulation(2800000);
            City montreal = new City(); montreal.setName("Montreal"); montreal.setState("QC"); montreal.setPopulation(1780000);
            City halifax = new City(); halifax.setName("Halifax"); halifax.setState("NS"); halifax.setPopulation(431000);
            cities.save(stJohns); cities.save(toronto); cities.save(montreal); cities.save(halifax);

            Airport yyt = new Airport(); yyt.setName("St. John's Intl"); yyt.setCode("YYT"); yyt.setCity(stJohns);
            Airport yyz = new Airport(); yyz.setName("Toronto Pearson"); yyz.setCode("YYZ"); yyz.setCity(toronto);
            Airport yul = new Airport(); yul.setName("Montréal–Trudeau"); yul.setCode("YUL"); yul.setCity(montreal);
            Airport yhz = new Airport(); yhz.setName("Halifax Stanfield"); yhz.setCode("YHZ"); yhz.setCity(halifax);
            airports.save(yyt); airports.save(yyz); airports.save(yul); airports.save(yhz);

            Aircraft a320 = new Aircraft(); a320.setType("A320"); a320.setAirlineName("Air Canada"); a320.setNumberOfPassengers(150);
            Aircraft b737 = new Aircraft(); b737.setType("B737"); b737.setAirlineName("WestJet"); b737.setNumberOfPassengers(160);
            Aircraft q400 = new Aircraft(); q400.setType("Q400"); q400.setAirlineName("Porter"); q400.setNumberOfPassengers(78);
            a320.getAirports().add(yyt); a320.getAirports().add(yyz);
            b737.getAirports().add(yyz); b737.getAirports().add(yul);
            q400.getAirports().add(yhz); q400.getAirports().add(yul);
            aircraft.save(a320); aircraft.save(b737); aircraft.save(q400);

            Passenger p1 = new Passenger(); p1.setFirstName("Aidan"); p1.setLastName("Lake"); p1.setPhoneNumber("709-000-0000"); p1.setCity(stJohns);
            Passenger p2 = new Passenger(); p2.setFirstName("Daphne"); p2.setLastName("Hart"); p2.setPhoneNumber("709-111-1111"); p2.setCity(toronto);
            Passenger p3 = new Passenger(); p3.setFirstName("Samir"); p3.setLastName("Patel"); p3.setPhoneNumber("416-222-3333"); p3.setCity(toronto);
            Passenger p4 = new Passenger(); p4.setFirstName("Élise"); p4.setLastName("Moreau"); p4.setPhoneNumber("514-444-5555"); p4.setCity(montreal);
            passengers.save(p1); passengers.save(p2); passengers.save(p3); passengers.save(p4);

            p1.getAircraft().add(a320); p1.getAircraft().add(b737);
            p2.getAircraft().add(a320); p2.getAircraft().add(q400);
            p3.getAircraft().add(b737);
            p4.getAircraft().add(q400); p4.getAircraft().add(a320);
            passengers.save(p1); passengers.save(p2); passengers.save(p3); passengers.save(p4);
        };
    }
}
