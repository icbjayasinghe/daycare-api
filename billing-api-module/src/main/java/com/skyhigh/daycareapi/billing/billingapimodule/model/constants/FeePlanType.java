package com.skyhigh.daycareapi.billing.billingapimodule.model.constants;

import com.fasterxml.jackson.annotation.JsonValue;


import jakarta.annotation.Generated;

import com.fasterxml.jackson.annotation.JsonCreator;

/**
 * Gets or Sets FeePlanType
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-12-01T19:50:21.352484-04:00[America/Halifax]", comments = "Generator version: 7.12.0")
public enum FeePlanType {
  
  HOURLY("HOURLY"),
  
  MONTHLY("MONTHLY");

  private String value;

  FeePlanType(String value) {
    this.value = value;
  }

  @JsonValue
  public String getValue() {
    return value;
  }

  @Override
  public String toString() {
    return String.valueOf(value);
  }

  @JsonCreator
  public static FeePlanType fromValue(String value) {
    for (FeePlanType b : FeePlanType.values()) {
      if (b.value.equals(value)) {
        return b;
      }
    }
    throw new IllegalArgumentException("Unexpected value '" + value + "'");
  }
}

