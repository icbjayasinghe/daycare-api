package com.skyhigh.domainmodule.model.constants;

import com.fasterxml.jackson.annotation.JsonValue;


import jakarta.annotation.Generated;

import com.fasterxml.jackson.annotation.JsonCreator;

/**
 * Gets or Sets NotificationType
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-12-15T17:53:53.431940-04:00[America/Halifax]", comments = "Generator version: 7.12.0")
public enum NotificationType {
  
  APPLICATION("APPLICATION"),
  
  PAYMENT("PAYMENT"),
  
  ENROLLMENT("ENROLLMENT"),
  
  MESSAGE("MESSAGE"),
  
  DOCUMENT("DOCUMENT"),
  
  SYSTEM("SYSTEM");

  private String value;

  NotificationType(String value) {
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
  public static NotificationType fromValue(String value) {
    for (NotificationType b : NotificationType.values()) {
      if (b.value.equals(value)) {
        return b;
      }
    }
    throw new IllegalArgumentException("Unexpected value '" + value + "'");
  }
}

