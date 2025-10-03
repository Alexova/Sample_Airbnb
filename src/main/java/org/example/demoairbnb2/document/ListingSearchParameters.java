package org.example.demoairbnb2.document;

public enum ListingSearchParameters {
  BEDS("beds"),
  BEDROOMS("bedrooms"),
  ACCOMMODATES("accommodates");

  private final String fieldName;

  ListingSearchParameters(String fieldName) {
    this.fieldName = fieldName;
  }

  public String getFieldName() {
    return fieldName;
  }
}
