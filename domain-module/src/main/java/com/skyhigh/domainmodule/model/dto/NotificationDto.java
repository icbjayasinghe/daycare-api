package com.skyhigh.domainmodule.model.dto;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.OffsetDateTime;
import java.util.Arrays;

import com.skyhigh.domainmodule.model.constants.NotificationType;
import com.skyhigh.domainmodule.model.constants.RecipientType;
import lombok.experimental.SuperBuilder;
import org.openapitools.jackson.nullable.JsonNullable;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.lang.Nullable;
import jakarta.validation.Valid;
import io.swagger.v3.oas.annotations.media.Schema;


import jakarta.annotation.Generated;

/**
 * NotificationDto
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-12-15T17:53:53.431940-04:00[America/Halifax]", comments = "Generator version: 7.12.0")
@SuperBuilder
public class NotificationDto {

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

  public NotificationDto id(Long id) {
    this.id = id;
    return this;
  }

  /**
   * Get id
   * @return id
   */

  @Schema(name = "id", accessMode = Schema.AccessMode.READ_ONLY, example = "1", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("id")
  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public NotificationDto recipientId(Long recipientId) {
    this.recipientId = recipientId;
    return this;
  }

  /**
   * Get recipientId
   * @return recipientId
   */

  @Schema(name = "recipientId", example = "101", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("recipientId")
  public Long getRecipientId() {
    return recipientId;
  }

  public void setRecipientId(Long recipientId) {
    this.recipientId = recipientId;
  }

  public NotificationDto recipientType(RecipientType recipientType) {
    this.recipientType = recipientType;
    return this;
  }

  /**
   * Get recipientType
   * @return recipientType
   */
  @Valid
  @Schema(name = "recipientType", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("recipientType")
  public RecipientType getRecipientType() {
    return recipientType;
  }

  public void setRecipientType(RecipientType recipientType) {
    this.recipientType = recipientType;
  }

  public NotificationDto title(String title) {
    this.title = title;
    return this;
  }

  /**
   * Get title
   * @return title
   */

  @Schema(name = "title", example = "Enrollment Approved", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("title")
  public String getTitle() {
    return title;
  }

  public void setTitle(String title) {
    this.title = title;
  }

  public NotificationDto message(String message) {
    this.message = message;
    return this;
  }

  /**
   * Get message
   * @return message
   */

  @Schema(name = "message", example = "Your daycare enrollment has been approved.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("message")
  public String getMessage() {
    return message;
  }

  public void setMessage(String message) {
    this.message = message;
  }

  public NotificationDto notificationType(NotificationType notificationType) {
    this.notificationType = notificationType;
    return this;
  }

  /**
   * Get notificationType
   * @return notificationType
   */
  @Valid
  @Schema(name = "notificationType", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("notificationType")
  public NotificationType getNotificationType() {
    return notificationType;
  }

  public void setNotificationType(NotificationType notificationType) {
    this.notificationType = notificationType;
  }

  public NotificationDto referenceType(String referenceType) {
    this.referenceType = JsonNullable.of(referenceType);
    return this;
  }

  /**
   * Get referenceType
   * @return referenceType
   */

  @Schema(name = "referenceType", example = "APPLICATION", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("referenceType")
  public JsonNullable<String> getReferenceType() {
    return referenceType;
  }

  public void setReferenceType(JsonNullable<String> referenceType) {
    this.referenceType = referenceType;
  }

  public NotificationDto referenceId(Long referenceId) {
    this.referenceId = JsonNullable.of(referenceId);
    return this;
  }

  /**
   * Get referenceId
   * @return referenceId
   */

  @Schema(name = "referenceId", example = "5001", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("referenceId")
  public JsonNullable<Long> getReferenceId() {
    return referenceId;
  }

  public void setReferenceId(JsonNullable<Long> referenceId) {
    this.referenceId = referenceId;
  }

  public NotificationDto isRead(Boolean isRead) {
    this.isRead = isRead;
    return this;
  }

  /**
   * Get isRead
   * @return isRead
   */

  @Schema(name = "isRead", example = "false", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("isRead")
  public Boolean getIsRead() {
    return isRead;
  }

  public void setIsRead(Boolean isRead) {
    this.isRead = isRead;
  }

  public NotificationDto readAt(OffsetDateTime readAt) {
    this.readAt = JsonNullable.of(readAt);
    return this;
  }

  /**
   * Get readAt
   * @return readAt
   */
  @Valid
  @Schema(name = "readAt", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("readAt")
  public JsonNullable<OffsetDateTime> getReadAt() {
    return readAt;
  }

  public void setReadAt(JsonNullable<OffsetDateTime> readAt) {
    this.readAt = readAt;
  }

  public NotificationDto createdAt(OffsetDateTime createdAt) {
    this.createdAt = createdAt;
    return this;
  }

  /**
   * Get createdAt
   * @return createdAt
   */
  @Valid
  @Schema(name = "createdAt", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("createdAt")
  public OffsetDateTime getCreatedAt() {
    return createdAt;
  }

  public void setCreatedAt(OffsetDateTime createdAt) {
    this.createdAt = createdAt;
  }

  public NotificationDto updatedAt(OffsetDateTime updatedAt) {
    this.updatedAt = updatedAt;
    return this;
  }

  /**
   * Get updatedAt
   * @return updatedAt
   */
  @Valid
  @Schema(name = "updatedAt", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("updatedAt")
  public OffsetDateTime getUpdatedAt() {
    return updatedAt;
  }

  public void setUpdatedAt(OffsetDateTime updatedAt) {
    this.updatedAt = updatedAt;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    NotificationDto notificationDto = (NotificationDto) o;
    return Objects.equals(this.id, notificationDto.id) &&
            Objects.equals(this.recipientId, notificationDto.recipientId) &&
            Objects.equals(this.recipientType, notificationDto.recipientType) &&
            Objects.equals(this.title, notificationDto.title) &&
            Objects.equals(this.message, notificationDto.message) &&
            Objects.equals(this.notificationType, notificationDto.notificationType) &&
            equalsNullable(this.referenceType, notificationDto.referenceType) &&
            equalsNullable(this.referenceId, notificationDto.referenceId) &&
            Objects.equals(this.isRead, notificationDto.isRead) &&
            equalsNullable(this.readAt, notificationDto.readAt) &&
            Objects.equals(this.createdAt, notificationDto.createdAt) &&
            Objects.equals(this.updatedAt, notificationDto.updatedAt);
  }

  private static <T> boolean equalsNullable(JsonNullable<T> a, JsonNullable<T> b) {
    return a == b || (a != null && b != null && a.isPresent() && b.isPresent() && Objects.deepEquals(a.get(), b.get()));
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, recipientId, recipientType, title, message, notificationType, hashCodeNullable(referenceType), hashCodeNullable(referenceId), isRead, hashCodeNullable(readAt), createdAt, updatedAt);
  }

  private static <T> int hashCodeNullable(JsonNullable<T> a) {
    if (a == null) {
      return 1;
    }
    return a.isPresent() ? Arrays.deepHashCode(new Object[]{a.get()}) : 31;
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class NotificationDto {\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    recipientId: ").append(toIndentedString(recipientId)).append("\n");
    sb.append("    recipientType: ").append(toIndentedString(recipientType)).append("\n");
    sb.append("    title: ").append(toIndentedString(title)).append("\n");
    sb.append("    message: ").append(toIndentedString(message)).append("\n");
    sb.append("    notificationType: ").append(toIndentedString(notificationType)).append("\n");
    sb.append("    referenceType: ").append(toIndentedString(referenceType)).append("\n");
    sb.append("    referenceId: ").append(toIndentedString(referenceId)).append("\n");
    sb.append("    isRead: ").append(toIndentedString(isRead)).append("\n");
    sb.append("    readAt: ").append(toIndentedString(readAt)).append("\n");
    sb.append("    createdAt: ").append(toIndentedString(createdAt)).append("\n");
    sb.append("    updatedAt: ").append(toIndentedString(updatedAt)).append("\n");
    sb.append("}");
    return sb.toString();
  }

  /**
   * Convert the given object to string with each line indented by 4 spaces
   * (except the first line).
   */
  private String toIndentedString(Object o) {
    if (o == null) {
      return "null";
    }
    return o.toString().replace("\n", "\n    ");
  }
}

