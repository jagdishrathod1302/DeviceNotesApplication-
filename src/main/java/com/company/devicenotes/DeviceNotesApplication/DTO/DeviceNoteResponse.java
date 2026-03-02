package com.company.devicenotes.DeviceNotesApplication.DTO;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class DeviceNoteResponse {
    private Long id;
    private Long deviceId;
    private String note;
    private LocalDateTime createdAt;
    private String createdBy;
}
