package com.alexflanker89.event;

import lombok.EqualsAndHashCode;
import lombok.Value;

import java.time.LocalDateTime;

/**
 * Event representing document removal.
 */
@Value
@EqualsAndHashCode(callSuper = true)
public class DocumentEventRemove extends DocumentEvent {
    public DocumentEventRemove(LocalDateTime messageDate, String subsystem, String docGUID) {
        super(messageDate, subsystem, docGUID);
    }
}
