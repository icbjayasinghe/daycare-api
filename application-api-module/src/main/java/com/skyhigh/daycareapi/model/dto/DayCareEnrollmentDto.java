package com.skyhigh.daycareapi.model.dto;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.LocalDate;
import java.util.Arrays;

import com.skyhigh.domainmodule.model.constants.EnrollmentStatus;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import org.openapitools.jackson.nullable.JsonNullable;
import org.springframework.format.annotation.DateTimeFormat;

import javax.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import jakarta.annotation.Generated;
import org.springframework.lang.Nullable;

/**
 * DayCareEnrollmentDto
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-10-21T19:10:00.949325-03:00[America/Halifax]")
@Builder
public class DayCareEnrollmentDto {

  private @Nullable Long id;

  private @Nullable ChildDto child;

  private @Nullable DayCareDto daycare;

  private EnrollmentStatus status;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  private @Nullable LocalDate enrollmentDate;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  private JsonNullable<LocalDate> endDate = JsonNullable.<LocalDate>undefined();

  private @Nullable String schedule;

  private @Nullable Boolean paymentEnabled;

  public DayCareEnrollmentDto() {
    super();
  }

  /**
   * Constructor with only required parameters
   */
  public DayCareEnrollmentDto(EnrollmentStatus status) {
    this.status = status;
  }

  public DayCareEnrollmentDto id(Long id) {
    this.id = id;
    return this;
  }

  /**
   * Get id
   * @return id
   */

  @Schema(name = "id", example = "1", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("id")
  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public DayCareEnrollmentDto child(ChildDto child) {
    this.child = child;
    return this;
  }

  /**
   * Get child
   * @return child
   */
  @jakarta.validation.Valid
  @Schema(name = "child", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("child")
  public ChildDto getChild() {
    return child;
  }

  public void setChild(ChildDto child) {
    this.child = child;
  }

  public DayCareEnrollmentDto daycare(DayCareDto daycare) {
    this.daycare = daycare;
    return this;
  }

  /**
   * Get daycare
   * @return daycare
   */
  @jakarta.validation.Valid
  @Schema(name = "daycare", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("daycare")
  public DayCareDto getDaycare() {
    return daycare;
  }

  public void setDaycare(DayCareDto daycare) {
    this.daycare = daycare;
  }

  public DayCareEnrollmentDto status(EnrollmentStatus status) {
    this.status = status;
    return this;
  }

  /**
   * Get status
   * @return status
   */
  @NotNull
  @jakarta.validation.Valid
  @Schema(name = "status", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("status")
  public EnrollmentStatus getStatus() {
    return status;
  }

  public void setStatus(EnrollmentStatus status) {
    this.status = status;
  }

  public DayCareEnrollmentDto enrollmentDate(LocalDate enrollmentDate) {
    this.enrollmentDate = enrollmentDate;
    return this;
  }

  /**
   * Date the child enrolled in the daycare
   * @return enrollmentDate
   */
  @jakarta.validation.Valid
  @Schema(name = "enrollmentDate", example = "2026-10-21", description = "Date the child enrolled in the daycare", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("enrollmentDate")
  public LocalDate getEnrollmentDate() {
    return enrollmentDate;
  }

  public void setEnrollmentDate(LocalDate enrollmentDate) {
    this.enrollmentDate = enrollmentDate;
  }

  public DayCareEnrollmentDto endDate(LocalDate endDate) {
    this.endDate = JsonNullable.of(endDate);
    return this;
  }

  /**
   * Date the enrollment ended
   * @return endDate
   */
  @Valid
  @Schema(name = "endDate", example = "2027-10-21", description = "Date the enrollment ended", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("endDate")
  public JsonNullable<LocalDate> getEndDate() {
    return endDate;
  }

  public void setEndDate(JsonNullable<LocalDate> endDate) {
    this.endDate = endDate;
  }

  public DayCareEnrollmentDto schedule(String schedule) {
    this.schedule = schedule;
    return this;
  }

  /**
   * Child's daycare attendance schedule
   * @return schedule
   */

  @Schema(name = "schedule", example = "Monday-Friday, 8:00 AM - 5:00 PM", description = "Child's daycare attendance schedule", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("schedule")
  public String getSchedule() {
    return schedule;
  }

  public void setSchedule(String schedule) {
    this.schedule = schedule;
  }

  public DayCareEnrollmentDto paymentEnabled(Boolean paymentEnabled) {
    this.paymentEnabled = paymentEnabled;
    return this;
  }

  /**
   * Indicates if the child is enrolled in a payment plan
   * @return paymentEnabled
   */

  @Schema(name = "paymentEnabled", example = "false", description = "Indicates if the child is enrolled in a payment plan", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("paymentEnabled")
  public Boolean getPaymentEnabled() {
    return paymentEnabled;
  }

  public void setPaymentEnabled(Boolean paymentEnabled) {
    this.paymentEnabled = paymentEnabled;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    DayCareEnrollmentDto dayCareEnrollmentDto = (DayCareEnrollmentDto) o;
    return Objects.equals(this.id, dayCareEnrollmentDto.id) &&
            Objects.equals(this.child, dayCareEnrollmentDto.child) &&
            Objects.equals(this.daycare, dayCareEnrollmentDto.daycare) &&
            Objects.equals(this.status, dayCareEnrollmentDto.status) &&
            Objects.equals(this.enrollmentDate, dayCareEnrollmentDto.enrollmentDate) &&
            equalsNullable(this.endDate, dayCareEnrollmentDto.endDate) &&
            Objects.equals(this.schedule, dayCareEnrollmentDto.schedule) &&
            Objects.equals(this.paymentEnabled, dayCareEnrollmentDto.paymentEnabled);
  }

  private static <T> boolean equalsNullable(JsonNullable<T> a, JsonNullable<T> b) {
    return a == b || (a != null && b != null && a.isPresent() && b.isPresent() && Objects.deepEquals(a.get(), b.get()));
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, child, daycare, status, enrollmentDate, hashCodeNullable(endDate), schedule, paymentEnabled);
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
    sb.append("class DayCareEnrollmentDto {\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    child: ").append(toIndentedString(child)).append("\n");
    sb.append("    daycare: ").append(toIndentedString(daycare)).append("\n");
    sb.append("    status: ").append(toIndentedString(status)).append("\n");
    sb.append("    enrollmentDate: ").append(toIndentedString(enrollmentDate)).append("\n");
    sb.append("    endDate: ").append(toIndentedString(endDate)).append("\n");
    sb.append("    schedule: ").append(toIndentedString(schedule)).append("\n");
    sb.append("    paymentEnabled: ").append(toIndentedString(paymentEnabled)).append("\n");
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

  public DayCareEnrollmentDto(@Nullable Long id, @Nullable ChildDto child, @Nullable DayCareDto daycare, EnrollmentStatus status, @Nullable LocalDate enrollmentDate, JsonNullable<LocalDate> endDate, @Nullable String schedule, @Nullable Boolean paymentEnabled) {
    this.id = id;
    this.child = child;
    this.daycare = daycare;
    this.status = status;
    this.enrollmentDate = enrollmentDate;
    this.endDate = endDate;
    this.schedule = schedule;
    this.paymentEnabled = paymentEnabled;
  }

}

