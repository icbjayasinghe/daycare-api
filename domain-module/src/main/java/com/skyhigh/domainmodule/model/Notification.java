package com.skyhigh.domainmodule.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.skyhigh.domainmodule.model.constants.NotificationType;
import com.skyhigh.domainmodule.model.constants.RecipientType;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.annotation.Generated;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.Valid;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import org.openapitools.jackson.nullable.JsonNullable;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.lang.Nullable;

import java.time.OffsetDateTime;
import java.util.Arrays;
import java.util.Objects;


@Entity
@SuperBuilder
@Getter
@Setter
public class Notification {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private @Nullable Long id;

  private @Nullable Long recipientId;

  private @Nullable RecipientType recipientType;

  private @Nullable String title;

  private @Nullable String message;

  private @Nullable NotificationType notificationType;

  private JsonNullable<String> referenceType = JsonNullable.<String>undefined();

  private JsonNullable<Long> referenceId = JsonNullable.<Long>undefined();

  private @Nullable Boolean isRead;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  private JsonNullable<OffsetDateTime> readAt = JsonNullable.<OffsetDateTime>undefined();

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  private @Nullable OffsetDateTime createdAt;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  private @Nullable OffsetDateTime updatedAt;

  public Notification() {
  }

  public Notification(Long id, @Nullable Long recipientId, @Nullable RecipientType recipientType, @Nullable String title, @Nullable String message, @Nullable NotificationType notificationType, JsonNullable<String> referenceType, JsonNullable<Long> referenceId, @Nullable Boolean isRead, JsonNullable<OffsetDateTime> readAt, @Nullable OffsetDateTime createdAt, @Nullable OffsetDateTime updatedAt) {
    this.id = id;
    this.recipientId = recipientId;
    this.recipientType = recipientType;
    this.title = title;
    this.message = message;
    this.notificationType = notificationType;
    this.referenceType = referenceType;
    this.referenceId = referenceId;
    this.isRead = isRead;
    this.readAt = readAt;
    this.createdAt = createdAt;
    this.updatedAt = updatedAt;
  }
}

