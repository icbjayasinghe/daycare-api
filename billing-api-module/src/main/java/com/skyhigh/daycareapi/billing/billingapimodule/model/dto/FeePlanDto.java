package com.skyhigh.daycareapi.billing.billingapimodule.model.dto;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.Arrays;

import com.skyhigh.daycareapi.billing.billingapimodule.model.constants.FeePlanType;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import org.openapitools.jackson.nullable.JsonNullable;
import org.springframework.format.annotation.DateTimeFormat;

import io.swagger.v3.oas.annotations.media.Schema;


import jakarta.annotation.Generated;
import org.springframework.lang.Nullable;

/**
 * FeePlanDto
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-11-01T07:22:24.607646-04:00[America/Halifax]")
public class FeePlanDto {

  private @Nullable Long id;

  private Long daycareId;

  private String name;

  private @Nullable String description;

  private Double amount;

  private Double hoursPerDay;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  private @Nullable LocalDate effectiveFrom;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  private @Nullable LocalDate effectiveTo;

  private Boolean active = true;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  private @Nullable OffsetDateTime createdAt;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  private @Nullable LocalDate updatedAt;

  private FeePlanType feePlanType;

  public FeePlanDto() {
    super();
  }

  /**
   * Constructor with only required parameters
   */
  public FeePlanDto(Long daycareId, String name, Double amount, Double hoursPerDay, FeePlanType feePlanType) {
    this.daycareId = daycareId;
    this.name = name;
    this.amount = amount;
    this.hoursPerDay = hoursPerDay;
    this.feePlanType = feePlanType;
  }

  public FeePlanDto id(Long id) {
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

  public FeePlanDto daycareId(Long daycareId) {
    this.daycareId = daycareId;
    return this;
  }

  /**
   * Get daycareId
   * @return daycareId
   */
  @NotNull
  @Schema(name = "daycareId", example = "10", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("daycareId")
  public Long getDaycareId() {
    return daycareId;
  }

  public void setDaycareId(Long daycareId) {
    this.daycareId = daycareId;
  }

  public FeePlanDto name(String name) {
    this.name = name;
    return this;
  }

  /**
   * Get name
   * @return name
   */
  @NotNull
  @Schema(name = "name", example = "Full-time care", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("name")
  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public FeePlanDto description(String description) {
    this.description = description;
    return this;
  }

  /**
   * Get description
   * @return description
   */

  @Schema(name = "description", example = "Full-day childcare from Monday to Friday", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("description")
  public String getDescription() {
    return description;
  }

  public void setDescription(String description) {
    this.description = description;
  }

  public FeePlanDto amount(Double amount) {
    this.amount = amount;
    return this;
  }

  /**
   * Get amount
   * @return amount
   */
  @NotNull
  @Schema(name = "amount", example = "900.0", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("amount")
  public Double getAmount() {
    return amount;
  }

  public void setAmount(Double amount) {
    this.amount = amount;
  }

  public FeePlanDto hoursPerDay(Double hoursPerDay) {
    this.hoursPerDay = hoursPerDay;
    return this;
  }

  /**
   * Get hoursPerDay
   * @return hoursPerDay
   */
  @NotNull
  @Schema(name = "hoursPerDay", example = "8", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("hoursPerDay")
  public Double getHoursPerDay() {
    return hoursPerDay;
  }

  public void setHoursPerDay(Double hoursPerDay) {
    this.hoursPerDay = hoursPerDay;
  }

  public FeePlanDto effectiveFrom(LocalDate effectiveFrom) {
    this.effectiveFrom = effectiveFrom;
    return this;
  }

  /**
   * Get effectiveFrom
   * @return effectiveFrom
   */
  @jakarta.validation.Valid
  @Schema(name = "effectiveFrom", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("effectiveFrom")
  public LocalDate getEffectiveFrom() {
    return effectiveFrom;
  }

  public void setEffectiveFrom(LocalDate effectiveFrom) {
    this.effectiveFrom = effectiveFrom;
  }

  public FeePlanDto effectiveTo(LocalDate effectiveTo) {
    this.effectiveTo = effectiveTo;
    return this;
  }

  /**
   * Get effectiveTo
   * @return effectiveTo
   */
  @jakarta.validation.Valid
  @Schema(name = "effectiveTo", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("effectiveTo")
  public LocalDate getEffectiveTo() {
    return effectiveTo;
  }

  public void setEffectiveTo(LocalDate effectiveTo) {
    this.effectiveTo = effectiveTo;
  }

  public FeePlanDto active(Boolean active) {
    this.active = active;
    return this;
  }

  /**
   * Get active
   * @return active
   */

  @Schema(name = "active", example = "true", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("active")
  public Boolean getActive() {
    return active;
  }

  public void setActive(Boolean active) {
    this.active = active;
  }

  public FeePlanDto createdAt(OffsetDateTime createdAt) {
    this.createdAt = createdAt;
    return this;
  }

  /**
   * Get createdAt
   * @return createdAt
   */
  @jakarta.validation.Valid
  @Schema(name = "createdAt", accessMode = Schema.AccessMode.READ_ONLY, requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("createdAt")
  public OffsetDateTime getCreatedAt() {
    return createdAt;
  }

  public void setCreatedAt(OffsetDateTime createdAt) {
    this.createdAt = createdAt;
  }

  public FeePlanDto updatedAt(LocalDate updatedAt) {
    this.updatedAt = updatedAt;
    return this;
  }

  /**
   * Get updatedAt
   * @return updatedAt
   */
  @jakarta.validation.Valid
  @Schema(name = "updatedAt", accessMode = Schema.AccessMode.READ_ONLY, requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("updatedAt")
  public LocalDate getUpdatedAt() {
    return updatedAt;
  }

  public void setUpdatedAt(LocalDate updatedAt) {
    this.updatedAt = updatedAt;
  }

  public FeePlanDto feePlanType(FeePlanType feePlanType) {
    this.feePlanType = feePlanType;
    return this;
  }

  /**
   * Get feePlanType
   * @return feePlanType
   */
  @NotNull @Valid
  @Schema(name = "feePlanType", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("feePlanType")
  public FeePlanType getFeePlanType() {
    return feePlanType;
  }

  public void setFeePlanType(FeePlanType feePlanType) {
    this.feePlanType = feePlanType;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    FeePlanDto feePlanDto = (FeePlanDto) o;
    return Objects.equals(this.id, feePlanDto.id) &&
            Objects.equals(this.daycareId, feePlanDto.daycareId) &&
            Objects.equals(this.name, feePlanDto.name) &&
            Objects.equals(this.description, feePlanDto.description) &&
            Objects.equals(this.amount, feePlanDto.amount) &&
            Objects.equals(this.hoursPerDay, feePlanDto.hoursPerDay) &&
            Objects.equals(this.effectiveFrom, feePlanDto.effectiveFrom) &&
            Objects.equals(this.effectiveTo, feePlanDto.effectiveTo) &&
            Objects.equals(this.active, feePlanDto.active) &&
            Objects.equals(this.createdAt, feePlanDto.createdAt) &&
            Objects.equals(this.updatedAt, feePlanDto.updatedAt) &&
            Objects.equals(this.feePlanType, feePlanDto.feePlanType);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, daycareId, name, description, amount, hoursPerDay, effectiveFrom, effectiveTo, active, createdAt, updatedAt, feePlanType);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class FeePlanDto {\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    daycareId: ").append(toIndentedString(daycareId)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    description: ").append(toIndentedString(description)).append("\n");
    sb.append("    amount: ").append(toIndentedString(amount)).append("\n");
    sb.append("    hoursPerDay: ").append(toIndentedString(hoursPerDay)).append("\n");
    sb.append("    effectiveFrom: ").append(toIndentedString(effectiveFrom)).append("\n");
    sb.append("    effectiveTo: ").append(toIndentedString(effectiveTo)).append("\n");
    sb.append("    active: ").append(toIndentedString(active)).append("\n");
    sb.append("    createdAt: ").append(toIndentedString(createdAt)).append("\n");
    sb.append("    updatedAt: ").append(toIndentedString(updatedAt)).append("\n");
    sb.append("    feePlanType: ").append(toIndentedString(feePlanType)).append("\n");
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

