package com.d0031n.project.schedule;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class CanvasSyncService {

    @Value("${canvas.api.url}")
    private String canvasUrl;

    @Value("${canvas.api.token}")
    private String canvasToken;

    private final RestTemplate restTemplate;

    @Autowired
    public CanvasSyncService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public void createEvent(CanvasCalendarEvent event) {
        String url = canvasUrl + "/calendar_events";

        // Canvas API förväntar sig ofta att parametrar wrappas, men för POST /calendar_events
        // skickar vi "calendar_event[title]" osv om vi kör form-data, eller ett JSON objekt
        // som ser ut som { "calendar_event": { ... } }
        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("calendar_event", event);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(canvasToken);

        HttpEntity<Map<String, Object>> request = new HttpEntity<>(requestBody, headers);

        try {
            ResponseEntity<String> response = restTemplate.postForEntity(url, request, String.class);
            System.out.println("Skickat till Canvas: " + event.getTitle() + " [Status: " + response.getStatusCode() + "]");
        } catch (Exception e) {
            System.err.println("Fel vid sändning till Canvas: " + e.getMessage());
        }
    }
}