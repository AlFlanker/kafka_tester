package com.alexflanker89.event;

import jakarta.annotation.Nullable;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import org.hibernate.validator.constraints.Length;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Value;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Event containing document information.
 */
@Value
@EqualsAndHashCode(callSuper = true)
public class DocumentEventInfo extends DocumentEvent {

    /**
     * Наименование подсистемы
     */
    @NotNull
    @Length(min = 1, max = 100)
    String subsystemName;

    /**
     * Идентификатор типа документа
     */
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
     * Статус документа
     */
    @NotNull
    @Length(min = 1, max = 100)
    String docState;

    /**
     * Организация владелец
     */
    @NotNull
    @Length(min = 1, max = 100)
    String organization;

    /**
     * Список ответственных пользователей
     */
    @Valid
    @Nullable
    List<@Length(min = 1, max = 100) String> users;

    /**
     * Блок бизнес атрибутов
     */
    @Valid
    @NotNull
    DocumentAttributes document;

    @Builder
    public record DocumentAttributes(
            @NotNull LocalDateTime docDate,
            @NotNull @Length(min = 1, max = 100) String docNum,
            @NotNull @Length(min = 1, max = 100) String tofk,
            @NotNull @Length(min = 1, max = 100) String account,
            @NotNull LocalDateTime tofkReceptionTime
    ) {}

    @SuppressWarnings("java:S107")
    public DocumentEventInfo(
            LocalDateTime messageDate,
            String subsystem,
            String docGUID,
            String subsystemName,
            String docTypeId,
            String docTypeName,
            String docState,
            String organization,
            @Nullable List<String> users,
            DocumentAttributes document
    ) {
        super(messageDate, subsystem, docGUID);
        this.subsystemName = subsystemName;
        this.docTypeId = docTypeId;
        this.docTypeName = docTypeName;
        this.docState = docState;
        this.organization = organization;
        this.users = users;
        this.document = document;
    }
}
