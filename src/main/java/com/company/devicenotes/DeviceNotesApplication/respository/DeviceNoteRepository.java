package com.company.devicenotes.DeviceNotesApplication.respository;

import com.company.devicenotes.DeviceNotesApplication.entity.DeviceNote;
import org.springframework.data.jpa.repository.JpaRepository;

import java.awt.print.Pageable;
import java.util.List;

public interface DeviceNoteRepository extends JpaRepository<DeviceNote, Long> {

    List<DeviceNote> findByDeviceIdOrderByCreatedAtDesc(Long deviceId, Pageable pageable);
}
