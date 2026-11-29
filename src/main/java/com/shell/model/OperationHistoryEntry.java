package com.shell.model;

import com.shell.filesystem.event.FileSystemEventType;

import java.time.LocalDateTime;

public record OperationHistoryEntry(
        long id,
        FileSystemEventType operationType,
        String sourcePath,
        String destinationPath,
        OperationStatus status,
        String message,
        LocalDateTime createdAt
) {
}
