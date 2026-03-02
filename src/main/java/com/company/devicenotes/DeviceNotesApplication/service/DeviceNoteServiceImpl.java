package com.company.devicenotes.DeviceNotesApplication.service;

import com.company.devicenotes.DeviceNotesApplication.DTO.CreateNoteRequest;
import com.company.devicenotes.DeviceNotesApplication.DTO.DeviceNoteResponse;
import com.company.devicenotes.DeviceNotesApplication.entity.DeviceNote;
import com.company.devicenotes.DeviceNotesApplication.respository.DeviceNoteRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.coyote.BadRequestException;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.awt.print.Pageable;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class DeviceNoteServiceImpl {

    private final DeviceNoteRepository repository;



    /**
     * Create note with validation logic
     */

    @Transactional  // Required for DB consistency
    public DeviceNoteResponse createNote(Long deviceId, String username, CreateNoteRequest request) throws BadRequestException {

        if (username == null || username.isBlank()) {
            log.warn("Missing X-User header");
            throw new BadRequestException("X-User header is required");
        }

        if (request.getNote() == null || request.getNote().isBlank()) {
            log.warn("Blank note provided for deviceId={}", deviceId);
            throw new BadRequestException("Note must not be blank");
        }

        if (request.getNote().length() > 1000) {
            throw new BadRequestException("Note length must not exceed 1000 characters");
        }

        DeviceNote note = DeviceNote.builder()
                .deviceId(deviceId)
                .note(request.getNote())
                .createdAt(LocalDateTime.now())
                .createdBy(username)
                .build();

        DeviceNote saved = repository.save(note);

        log.info("Note created with id={} for deviceId={}", saved.getId(), deviceId);

        return mapToResponse(saved);
    }

    /**
     * Fetch notes ordered by createdAt DESC with limit
     */

    public List<DeviceNoteResponse> getNotes(Long deviceId, Integer limit) throws BadRequestException {

        int finalLimit = (limit == null) ? 20 : limit;

        if (finalLimit < 1 || finalLimit > 100) {
            throw new BadRequestException("Limit must be between 1 and 100");
        }

        List<DeviceNote> notes = repository.findByDeviceIdOrderByCreatedAtDesc(
                deviceId,
                (Pageable) PageRequest.of(0, finalLimit)
        );

        return notes.stream()
                .map(this::mapToResponse)
                .toList();
    }

    private DeviceNoteResponse mapToResponse(DeviceNote note) {
        return DeviceNoteResponse.builder()
                .id(note.getId())
                .deviceId(note.getDeviceId())
                .note(note.getNote())
                .createdAt(note.getCreatedAt())
                .createdBy(note.getCreatedBy())
                .build();
    }
}
