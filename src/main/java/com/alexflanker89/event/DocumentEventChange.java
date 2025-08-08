package com.alexflanker89.event;

import jakarta.annotation.Nullable;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import org.hibernate.validator.constraints.Length;
import lombok.EqualsAndHashCode;
import lombok.Value;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Event representing document changes.
 */
@Value
@EqualsAndHashCode(callSuper = true)
public class DocumentEventChange extends DocumentEvent {

    @NotNull
    @Length(min = 1, max = 100)
    String subsystemName;
    /**
     * Статус документа
     */
    @Length(min = 1, max = 100)
    String docState;

    @NotNull
    @Length(min = 1, max = 100)
    String docTypeId;
    /**
     * Наименование типа документа
     */
    @NotNull
    @Length(min = 1, max = 100)
    String docTypeName;
    /**
     * Список ответственных пользователей
     */
    @Valid
    @Nullable
    List<@Length(min = 1, max = 100) String> users;
    /**
     * Список добавляемых пользователей
     */
    @Valid
    @Nullable
    List<@Length(min = 1, max = 100) String> addUsers;
    /**
     * Список убираемых пользователей
     */
    @Valid
    @Nullable
    List<@Length(min = 1, max = 100) String> removeUsers;

    public DocumentEventChange(
            LocalDateTime messageDate,
            String subsystem,
            String docGUID,
            String subsystemName,
            String docState,
            String docTypeId,
            String docTypeName,
            @Nullable List<@Length(min = 1, max = 100) String> addUsers,
            @Nullable List<@Length(min = 1, max = 100) String> removeUsers,
            @Nullable List<@Length(min = 1, max = 100) String> users
    ) {
        super(messageDate, subsystem, docGUID);
        this.subsystemName = subsystemName;
        this.docState = docState;
        this.docTypeId = docTypeId;
        this.docTypeName = docTypeName;
        this.addUsers = addUsers;
        this.removeUsers = removeUsers;
        this.users = users;
    }
}
