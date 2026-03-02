package com.company.devicenotes.DeviceNotesApplication.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "device_note")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DeviceNote {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;  // Auto generated primary key

    @Column(name = "device_id", nullable = false)
    private Long deviceId;  // Associated device ID

    @Column(nullable = false, columnDefinition = "TEXT")
    private String note;  // Note content (validated at service layer)

    @Column(name = "created_at")
    private LocalDateTime createdAt;  // Timestamp

    @Column(name = "created_by", nullable = false)
    private String createdBy;

}
