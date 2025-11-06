package com.sprintweek.cli;

import com.sprintweek.cli.dto.*;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import org.mockito.Mockito;

public class FlightServiceTest {
    @Test
    void cityAirports_returnsList(){
        ApiClient api = mock(ApiClient.class);
        FlightService svc = new FlightService(api);
        when(api.getList(eq("/api/q/city-airports"), any()))
            .thenReturn(List.of(new CityAirportsDTO(1L, "St. John's", List.of("YYT"))));
        var res = svc.cityAirports();
        assertEquals(1, res.size());
        assertEquals("YYT", res.get(0).airportCodes().get(0));
    }

    @Test
    void passengerAircraft_returnsTypes(){
        ApiClient api = mock(ApiClient.class);
        FlightService svc = new FlightService(api);
        when(api.getList(eq("/api/q/passenger-aircraft"), any()))
            .thenReturn(List.of(new PassengerAircraftDTO(1L, "Aidan Lake", List.of("A320"))));
        var res = svc.passengerAircraft();
        assertTrue(res.get(0).aircraftTypes().contains("A320"));
    }

    @Test
    void aircraftAirports_returnsCodes(){
        ApiClient api = mock(ApiClient.class);
        FlightService svc = new FlightService(api);
        when(api.getList(eq("/api/q/aircraft-airports"), any()))
            .thenReturn(List.of(new AircraftAirportsDTO(1L, "A320", List.of("YYT","YYZ"))));
        var res = svc.aircraftAirports();
        assertEquals(List.of("YYT","YYZ"), res.get(0).airportCodes());
    }

    @Test
    void passengerAirports_distinct(){
        ApiClient api = mock(ApiClient.class);
        FlightService svc = new FlightService(api);
        when(api.getList(eq("/api/q/passenger-airports"), any()))
            .thenReturn(List.of(new PassengerAirportsDTO(1L, "Aidan Lake", List.of("YYT","YYZ"))));
        var res = svc.passengerAirports();
        assertEquals(2, res.get(0).airportCodes().size());
    }
}
