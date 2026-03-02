package com.company.devicenotes.DeviceNotesApplication.service;

import com.company.devicenotes.DeviceNotesApplication.DTO.CreateNoteRequest;
import com.company.devicenotes.DeviceNotesApplication.DTO.DeviceNoteResponse;

import java.util.List;

public interface DeviceNoteService {

    DeviceNoteResponse createNote(Long deviceId, String username, CreateNoteRequest request);

    List<DeviceNoteResponse> getNotes(Long deviceId, Integer limit);
}
