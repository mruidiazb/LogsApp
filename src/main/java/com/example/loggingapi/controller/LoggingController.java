package com.example.loggingapi.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;
import org.springframework.http.HttpStatus;

@RestController
@RequestMapping("/logging")
public class LoggingController {

    private static final Logger log = LoggerFactory.getLogger(LoggingController.class);
    private static final Logger traceLog = LoggerFactory.getLogger("ServiceTracesLogger");

    @PostMapping("/logs")
    public ResponseEntity<Map<String, Boolean>> receiveKongLogs(@RequestBody(required = false) String logPayload) {
        try {
            String singleLinePayload = (logPayload != null) 
                    ? logPayload.replaceAll("[\\r\\n]+", " ").trim() 
                    : "";
            traceLog.info("KONG_LOG: {}", singleLinePayload);
            return ResponseEntity.ok(Map.of("status", true));
        } catch (Exception e) {
            log.error("Error al escribir log de Kong", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of("status", false));
        }
    }
}
