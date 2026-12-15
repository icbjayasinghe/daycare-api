package com.skyhigh.domainmodule.model.dto;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.springframework.lang.Nullable;
import io.swagger.v3.oas.annotations.media.Schema;


import jakarta.annotation.Generated;

/**
 * NotificationCountDto
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-12-15T18:53:41.268140-04:00[America/Halifax]", comments = "Generator version: 7.12.0")
public class NotificationCountDto {

  private @Nullable Long unreadCount;

  public NotificationCountDto unreadCount(Long unreadCount) {
    this.unreadCount = unreadCount;
    return this;
  }

  /**
   * Get unreadCount
   * @return unreadCount
   */
  
  @Schema(name = "unreadCount", example = "5", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("unreadCount")
  public Long getUnreadCount() {
    return unreadCount;
  }

  public void setUnreadCount(Long unreadCount) {
    this.unreadCount = unreadCount;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    NotificationCountDto notificationCountDto = (NotificationCountDto) o;
    return Objects.equals(this.unreadCount, notificationCountDto.unreadCount);
  }

  @Override
  public int hashCode() {
    return Objects.hash(unreadCount);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class NotificationCountDto {\n");
    sb.append("    unreadCount: ").append(toIndentedString(unreadCount)).append("\n");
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

