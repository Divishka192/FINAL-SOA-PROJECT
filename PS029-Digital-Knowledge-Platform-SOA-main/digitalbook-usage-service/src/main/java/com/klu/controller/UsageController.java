package com.klu.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.klu.entity.AccessLog;
import com.klu.entity.ReadingHistory;
import com.klu.entity.ReadingSession;
import com.klu.service.UsageService;

@RestController
@RequestMapping("/usage")
public class UsageController {

    private final UsageService service;

    public UsageController(UsageService service) {
        this.service = service;
    }

    // Save Reading Session
    @PostMapping("/session")
    public ReadingSession saveSession(
            @RequestBody ReadingSession session) {

        return service.saveSession(session);
    }

    // Save Reading History
    @PostMapping("/history")
    public ReadingHistory saveHistory(
            @RequestBody ReadingHistory history) {

        return service.saveHistory(history);
    }

    // Save Access Log
    @PostMapping("/log")
    public AccessLog saveLog(
            @RequestBody AccessLog log) {

        return service.saveLog(log);
    }

    // Get all Reading History
    @GetMapping("/history")
    public List<ReadingHistory> getAllHistory() {

        return service.getAllHistory();
    }

    // Get all Access Logs
    @GetMapping("/log")
    public List<AccessLog> getAllLogs() {

        return service.getAllLogs();
    }

    // Get all Reading Sessions
    @GetMapping("/session")
    public List<ReadingSession> getAllSessions() {

        return service.getAllSessions();
    }
}