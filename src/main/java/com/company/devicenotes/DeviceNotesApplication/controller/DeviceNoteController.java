package com.company.devicenotes.DeviceNotesApplication.controller;

import com.company.devicenotes.DeviceNotesApplication.DTO.CreateNoteRequest;
import com.company.devicenotes.DeviceNotesApplication.DTO.DeviceNoteResponse;
import com.company.devicenotes.DeviceNotesApplication.service.DeviceNoteService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/api/v1/devices")
@RequiredArgsConstructor
@Slf4j
public class DeviceNoteController {

    private final DeviceNoteService service;

    @PostMapping("/{deviceId}/notes")
    public DeviceNoteResponse createNote(
            @PathVariable Long deviceId,
            @RequestHeader(value = "X-User", required = false) String username,
            @RequestBody CreateNoteRequest request) {

        log.info("Incoming create note request for deviceId={} by user={}", deviceId, username);

        return service.createNote(deviceId, username, request);
    }

    @GetMapping("/{deviceId}/notes")
    public List<DeviceNoteResponse> getNotes(
            @PathVariable Long deviceId,
            @RequestParam(required = false) Integer limit) {

        return service.getNotes(deviceId, limit);
    }
}
