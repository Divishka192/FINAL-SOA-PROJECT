package com.klu.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.klu.entity.AccessLog;
import com.klu.entity.ReadingHistory;
import com.klu.entity.ReadingSession;

import com.klu.repository.AccessLogRepository;
import com.klu.repository.ReadingHistoryRepository;
import com.klu.repository.ReadingSessionRepository;

@Service
public class UsageService {

    private final ReadingSessionRepository sessionRepository;
    private final ReadingHistoryRepository historyRepository;
    private final AccessLogRepository logRepository;

    public UsageService(
            ReadingSessionRepository sessionRepository,
            ReadingHistoryRepository historyRepository,
            AccessLogRepository logRepository) {

        this.sessionRepository = sessionRepository;
        this.historyRepository = historyRepository;
        this.logRepository = logRepository;
    }

    // Save Reading Session
    public ReadingSession saveSession(
            ReadingSession session) {

        return sessionRepository.save(session);
    }

    // Save Reading History
    public ReadingHistory saveHistory(
            ReadingHistory history) {

        return historyRepository.save(history);
    }

    // Save Access Log
    public AccessLog saveLog(
            AccessLog log) {

        return logRepository.save(log);
    }

    // Get all Reading Sessions
    public List<ReadingSession> getAllSessions() {

        return sessionRepository.findAll();
    }

    // Get all Reading History
    public List<ReadingHistory> getAllHistory() {

        return historyRepository.findAll();
    }

    // Get all Access Logs
    public List<AccessLog> getAllLogs() {

        return logRepository.findAll();
    }
}