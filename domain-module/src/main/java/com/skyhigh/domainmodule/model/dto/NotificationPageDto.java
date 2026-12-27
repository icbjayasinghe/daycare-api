package com.skyhigh.domainmodule.model.dto;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.ArrayList;
import java.util.List;
import org.springframework.lang.Nullable;
import jakarta.validation.Valid;
import io.swagger.v3.oas.annotations.media.Schema;


import jakarta.annotation.Generated;

/**
 * NotificationPageDto
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-12-15T17:53:53.431940-04:00[America/Halifax]", comments = "Generator version: 7.12.0")
public class NotificationPageDto {

  @Valid
  private List<@Valid NotificationDto> content = new ArrayList<>();

  private @Nullable Long totalElements;

  private @Nullable Integer totalPages;

  private @Nullable Integer size;

  private @Nullable Integer number;

  private @Nullable Boolean first;

  private @Nullable Boolean last;

  private @Nullable Integer numberOfElements;

  private @Nullable Boolean empty;

  public NotificationPageDto content(List<@Valid NotificationDto> content) {
    this.content = content;
    return this;
  }

  public NotificationPageDto addContentItem(NotificationDto contentItem) {
    if (this.content == null) {
      this.content = new ArrayList<>();
    }
    this.content.add(contentItem);
    return this;
  }

  /**
   * Get content
   * @return content
   */
  @Valid
  @Schema(name = "content", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("content")
  public List<@Valid NotificationDto> getContent() {
    return content;
  }

  public void setContent(List<@Valid NotificationDto> content) {
    this.content = content;
  }

  public NotificationPageDto totalElements(Long totalElements) {
    this.totalElements = totalElements;
    return this;
  }

  /**
   * Get totalElements
   * @return totalElements
   */

  @Schema(name = "totalElements", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("totalElements")
  public Long getTotalElements() {
    return totalElements;
  }

  public void setTotalElements(Long totalElements) {
    this.totalElements = totalElements;
  }

  public NotificationPageDto totalPages(Integer totalPages) {
    this.totalPages = totalPages;
    return this;
  }

  /**
   * Get totalPages
   * @return totalPages
   */

  @Schema(name = "totalPages", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("totalPages")
  public Integer getTotalPages() {
    return totalPages;
  }

  public void setTotalPages(Integer totalPages) {
    this.totalPages = totalPages;
  }

  public NotificationPageDto size(Integer size) {
    this.size = size;
    return this;
  }

  /**
   * Get size
   * @return size
   */

  @Schema(name = "size", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("size")
  public Integer getSize() {
    return size;
  }

  public void setSize(Integer size) {
    this.size = size;
  }

  public NotificationPageDto number(Integer number) {
    this.number = number;
    return this;
  }

  /**
   * Get number
   * @return number
   */

  @Schema(name = "number", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("number")
  public Integer getNumber() {
    return number;
  }

  public void setNumber(Integer number) {
    this.number = number;
  }

  public NotificationPageDto first(Boolean first) {
    this.first = first;
    return this;
  }

  /**
   * Get first
   * @return first
   */

  @Schema(name = "first", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("first")
  public Boolean getFirst() {
    return first;
  }

  public void setFirst(Boolean first) {
    this.first = first;
  }

  public NotificationPageDto last(Boolean last) {
    this.last = last;
    return this;
  }

  /**
   * Get last
   * @return last
   */

  @Schema(name = "last", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("last")
  public Boolean getLast() {
    return last;
  }

  public void setLast(Boolean last) {
    this.last = last;
  }

  public NotificationPageDto numberOfElements(Integer numberOfElements) {
    this.numberOfElements = numberOfElements;
    return this;
  }

  /**
   * Get numberOfElements
   * @return numberOfElements
   */

  @Schema(name = "numberOfElements", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("numberOfElements")
  public Integer getNumberOfElements() {
    return numberOfElements;
  }

  public void setNumberOfElements(Integer numberOfElements) {
    this.numberOfElements = numberOfElements;
  }

  public NotificationPageDto empty(Boolean empty) {
    this.empty = empty;
    return this;
  }

  /**
   * Get empty
   * @return empty
   */

  @Schema(name = "empty", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("empty")
  public Boolean getEmpty() {
    return empty;
  }

  public void setEmpty(Boolean empty) {
    this.empty = empty;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    NotificationPageDto notificationPageDto = (NotificationPageDto) o;
    return Objects.equals(this.content, notificationPageDto.content) &&
            Objects.equals(this.totalElements, notificationPageDto.totalElements) &&
            Objects.equals(this.totalPages, notificationPageDto.totalPages) &&
            Objects.equals(this.size, notificationPageDto.size) &&
            Objects.equals(this.number, notificationPageDto.number) &&
            Objects.equals(this.first, notificationPageDto.first) &&
            Objects.equals(this.last, notificationPageDto.last) &&
            Objects.equals(this.numberOfElements, notificationPageDto.numberOfElements) &&
            Objects.equals(this.empty, notificationPageDto.empty);
  }

  @Override
  public int hashCode() {
    return Objects.hash(content, totalElements, totalPages, size, number, first, last, numberOfElements, empty);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class NotificationPageDto {\n");
    sb.append("    content: ").append(toIndentedString(content)).append("\n");
    sb.append("    totalElements: ").append(toIndentedString(totalElements)).append("\n");
    sb.append("    totalPages: ").append(toIndentedString(totalPages)).append("\n");
    sb.append("    size: ").append(toIndentedString(size)).append("\n");
    sb.append("    number: ").append(toIndentedString(number)).append("\n");
    sb.append("    first: ").append(toIndentedString(first)).append("\n");
    sb.append("    last: ").append(toIndentedString(last)).append("\n");
    sb.append("    numberOfElements: ").append(toIndentedString(numberOfElements)).append("\n");
    sb.append("    empty: ").append(toIndentedString(empty)).append("\n");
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

