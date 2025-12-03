package com.d0031n.project.schedule;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class ScheduleIntegrationService {

    private final TimeEditService timeEditService;
    private final CanvasSyncService canvasSyncService;

    @Value("${canvas.calendar.context}")
    private String targetContextCode;

    @Autowired
    public ScheduleIntegrationService(TimeEditService timeEditService, CanvasSyncService canvasSyncService) {
        this.timeEditService = timeEditService;
        this.canvasSyncService = canvasSyncService;
    }

    public String syncSchedule() {
        // 1. Hämta schemat (just nu hårdkodat)
        List<TimeEditReservation> reservations = timeEditService.fetchSchedule();
        int count = 0;

        // 2. Loopa och transformera
        for (TimeEditReservation res : reservations) {
            CanvasCalendarEvent event = mapToCanvasEvent(res);
            
            // 3. Skicka till Canvas
            canvasSyncService.createEvent(event);
            count++;
        }
        
        return "Synkronisering klar! Skickade " + count + " händelser till Canvas (" + targetContextCode + ").";
    }

    private CanvasCalendarEvent mapToCanvasEvent(TimeEditReservation res) {
        // Hämta data från kolumnerna
        // Index 0: Titel/Typ
        // Index 1: Plats
        // Index 2: Beskrivning/Lärare
        String title = res.getColumns().size() > 0 ? res.getColumns().get(0) : "Bokning";
        String location = res.getColumns().size() > 1 ? res.getColumns().get(1) : "";
        String teacher = res.getColumns().size() > 2 ? res.getColumns().get(2) : "";
        
        String description = "Importerad från TimeEdit. Lärare: " + teacher;

        // Formatera datum för Canvas (ISO8601). Enkelt format: YYYY-MM-DDTHH:MM:00
        // OBS: Detta antar lokal tid. För produktion bör tidszoner hanteras.
        String startAt = res.getStartDate() + "T" + res.getStartTime() + ":00";
        String endAt = res.getEndDate() + "T" + res.getEndTime() + ":00";

        return new CanvasCalendarEvent(
            targetContextCode,
            title,
            startAt,
            endAt,
            location,
            description
        );
    }
}