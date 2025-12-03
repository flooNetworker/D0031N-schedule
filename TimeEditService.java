package com.d0031n.project.schedule;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class TimeEditService {

    // Vi tar bort RestTemplate och URL tillfälligt för att testa Canvas-delen

    public List<TimeEditReservation> fetchSchedule() {
        System.out.println("Skapar MOCKAD (hårdkodad) data för testning...");

        List<TimeEditReservation> mockReservations = new ArrayList<>();

        // --- SKAPA EVENT 1 ---
        TimeEditReservation res1 = new TimeEditReservation();
        res1.setId("12345");
        res1.setStartDate("2025-01-10"); // Sätt datum framåt i tiden så du ser dem
        res1.setStartTime("10:00");
        res1.setEndDate("2025-01-10");
        res1.setEndTime("12:00");
        
        // Fyll i kolumnerna så som din mappare förväntar sig:
        // Index 0: Titel/Typ, Index 1: Plats, Index 2: Lärare
        res1.setColumns(Arrays.asList("Föreläsning Java", "A115", "Lars-Åke Lärare"));
        
        mockReservations.add(res1);

        // --- SKAPA EVENT 2 ---
        TimeEditReservation res2 = new TimeEditReservation();
        res2.setId("67890");
        res2.setStartDate("2025-01-11");
        res2.setStartTime("13:00");
        res2.setEndDate("2025-01-11");
        res2.setEndTime("15:00");
        res2.setColumns(Arrays.asList("Workshop Spring Boot", "D442", "Maja Mentor"));
        
        mockReservations.add(res2);

        System.out.println("Returnerar " + mockReservations.size() + " hårdkodade bokningar.");
        return mockReservations;
    }
}