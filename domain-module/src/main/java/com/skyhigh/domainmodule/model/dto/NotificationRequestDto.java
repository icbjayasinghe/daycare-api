package com.skyhigh.domainmodule.model.dto;

import java.util.Arrays;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.skyhigh.domainmodule.model.constants.NotificationType;
import com.skyhigh.domainmodule.model.constants.RecipientType;
import org.openapitools.jackson.nullable.JsonNullable;
import org.springframework.lang.Nullable;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import jakarta.annotation.Generated;

/**
 * NotificationRequestDto
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-12-15T17:53:53.431940-04:00[America/Halifax]", comments = "Generator version: 7.12.0")
public class NotificationRequestDto {

  private Long recipientId;

  private RecipientType recipientType;

  private String title;

  private String message;

  private NotificationType notificationType;

  private JsonNullable<String> referenceType = JsonNullable.<String>undefined();

  private JsonNullable<Long> referenceId = JsonNullable.<Long>undefined();

  public NotificationRequestDto() {
    super();
  }

  /**
   * Constructor with only required parameters
   */
  public NotificationRequestDto(Long recipientId, RecipientType recipientType, String title, String message, NotificationType notificationType) {
    this.recipientId = recipientId;
    this.recipientType = recipientType;
    this.title = title;
    this.message = message;
    this.notificationType = notificationType;
  }

  public NotificationRequestDto recipientId(Long recipientId) {
    this.recipientId = recipientId;
    return this;
  }

  /**
   * Get recipientId
   * @return recipientId
   */
  @NotNull
  @Schema(name = "recipientId", example = "101", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("recipientId")
  public Long getRecipientId() {
    return recipientId;
  }

  public void setRecipientId(Long recipientId) {
    this.recipientId = recipientId;
  }

  public NotificationRequestDto recipientType(RecipientType recipientType) {
    this.recipientType = recipientType;
    return this;
  }

  /**
   * Get recipientType
   * @return recipientType
   */
  @NotNull @Valid
  @Schema(name = "recipientType", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("recipientType")
  public RecipientType getRecipientType() {
    return recipientType;
  }

  public void setRecipientType(RecipientType recipientType) {
    this.recipientType = recipientType;
  }

  public NotificationRequestDto title(String title) {
    this.title = title;
    return this;
  }

  /**
   * Get title
   * @return title
   */
  @NotNull
  @Schema(name = "title", example = "Enrollment Approved", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("title")
  public String getTitle() {
    return title;
  }

  public void setTitle(String title) {
    this.title = title;
  }

  public NotificationRequestDto message(String message) {
    this.message = message;
    return this;
  }

  /**
   * Get message
   * @return message
   */
  @NotNull
  @Schema(name = "message", example = "Your daycare enrollment has been approved.", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("message")
  public String getMessage() {
    return message;
  }

  public void setMessage(String message) {
    this.message = message;
  }

  public NotificationRequestDto notificationType(NotificationType notificationType) {
    this.notificationType = notificationType;
    return this;
  }

  /**
   * Get notificationType
   * @return notificationType
   */
  @NotNull @Valid
  @Schema(name = "notificationType", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("notificationType")
  public NotificationType getNotificationType() {
    return notificationType;
  }

  public void setNotificationType(NotificationType notificationType) {
    this.notificationType = notificationType;
  }

  public NotificationRequestDto referenceType(String referenceType) {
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

  public NotificationRequestDto referenceId(Long referenceId) {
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

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    NotificationRequestDto notificationRequestDto = (NotificationRequestDto) o;
    return Objects.equals(this.recipientId, notificationRequestDto.recipientId) &&
            Objects.equals(this.recipientType, notificationRequestDto.recipientType) &&
            Objects.equals(this.title, notificationRequestDto.title) &&
            Objects.equals(this.message, notificationRequestDto.message) &&
            Objects.equals(this.notificationType, notificationRequestDto.notificationType) &&
            equalsNullable(this.referenceType, notificationRequestDto.referenceType) &&
            equalsNullable(this.referenceId, notificationRequestDto.referenceId);
  }

  private static <T> boolean equalsNullable(JsonNullable<T> a, JsonNullable<T> b) {
    return a == b || (a != null && b != null && a.isPresent() && b.isPresent() && Objects.deepEquals(a.get(), b.get()));
  }

  @Override
  public int hashCode() {
    return Objects.hash(recipientId, recipientType, title, message, notificationType, hashCodeNullable(referenceType), hashCodeNullable(referenceId));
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
    sb.append("class NotificationRequestDto {\n");
    sb.append("    recipientId: ").append(toIndentedString(recipientId)).append("\n");
    sb.append("    recipientType: ").append(toIndentedString(recipientType)).append("\n");
    sb.append("    title: ").append(toIndentedString(title)).append("\n");
    sb.append("    message: ").append(toIndentedString(message)).append("\n");
    sb.append("    notificationType: ").append(toIndentedString(notificationType)).append("\n");
    sb.append("    referenceType: ").append(toIndentedString(referenceType)).append("\n");
    sb.append("    referenceId: ").append(toIndentedString(referenceId)).append("\n");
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

