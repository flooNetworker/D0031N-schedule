package com.d0031n.project.schedule;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

// Mappar JSON-svaret från TimeEdit (se Bilaga 2 i din PDF)
@JsonIgnoreProperties(ignoreUnknown = true)
public class TimeEditReservation {
    
    private String id;
    
    @JsonProperty("startdate")
    private String startDate; // Ex: "2024-12-05"
    
    @JsonProperty("starttime")
    private String startTime; // Ex: "13:00"
    
    @JsonProperty("enddate")
    private String endDate;
    
    @JsonProperty("endtime")
    private String endTime;
    
    // TimeEdit returnerar en array med strängar för detaljer
    // Index 0: Typ (Lektion)
    // Index 1: Sal/Plats (Zoom, A1301...)
    // Index 2: Lärare
    // Index 3: Kurskod
    private List<String> columns;

    // Getters och Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    
    public String getStartDate() { return startDate; }
    public void setStartDate(String startDate) { this.startDate = startDate; }
    
    public String getStartTime() { return startTime; }
    public void setStartTime(String startTime) { this.startTime = startTime; }
    
    public String getEndDate() { return endDate; }
    public void setEndDate(String endDate) { this.endDate = endDate; }
    
    public String getEndTime() { return endTime; }
    public void setEndTime(String endTime) { this.endTime = endTime; }
    
    public List<String> getColumns() { return columns; }
    public void setColumns(List<String> columns) { this.columns = columns; }
}