package com.alexflanker89.event;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.hibernate.validator.constraints.Length;

import java.time.LocalDateTime;

import lombok.Data;

/**
 * Base class for document events.
 */
@Data
public abstract sealed class DocumentEvent implements DocumentIdentity permits DocumentEventChange, DocumentEventInfo, DocumentEventRemove {
    @NotNull
    private final LocalDateTime messageDate;
    @NotNull
    @Length(min = 1, max = 15)
    private final String subsystem;
    @NotBlank
    private final String docGUID;

    protected DocumentEvent(LocalDateTime messageDate, String subsystem, String docGUID) {
        this.messageDate = messageDate;
        this.subsystem = subsystem;
        this.docGUID = docGUID;
    }
}
