package com.company.devicenotes.DeviceNotesApplication.DTO;

import lombok.Data;

/**
 * Request body for creating a note
 */
@Data
public class CreateNoteRequest {

    private String note;
}
