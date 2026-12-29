package com.atacan.izmir.opendata.geojson;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Converts Izmir Open Data records into RFC 7946 GeoJSON FeatureCollection structures. */
public final class GeoJsonConverter {

  private GeoJsonConverter() {}

  public static Double normalizeCoordinate(Object value) {
    if (value == null) {
      return null;
    }
    if (value instanceof Number number) {
      double d = number.doubleValue();
      return Double.isFinite(d) ? d : null;
    }
    if (value instanceof String str) {
      String cleaned = str.trim().replace(',', '.');
      if (cleaned.isEmpty() || !cleaned.matches("^[+-]?(?:\\d+\\.?\\d*|\\.\\d+)$")) {
        return null;
      }
      double parsed = Double.parseDouble(cleaned);
      return Double.isFinite(parsed) ? parsed : null;
    }
    return null;
  }

  /**
   * Extracts [longitude, latitude] coordinates from common Izmir municipal field naming conventions
   * (BOYLAM/ENLEM, LokasyonX/LokasyonY, latitude/longitude, lat/lng).
   */
  public static double[] extractCoordinates(Map<String, ?> item) {
    if (item == null) {
      return null;
    }
    Double lat = null;
    Double lon = null;

    if (item.containsKey("BOYLAM") && item.containsKey("ENLEM")) {
      lon = normalizeCoordinate(item.get("BOYLAM"));
      lat = normalizeCoordinate(item.get("ENLEM"));
    } else if (item.containsKey("Boylam") && item.containsKey("Enlem")) {
      lon = normalizeCoordinate(item.get("Boylam"));
      lat = normalizeCoordinate(item.get("Enlem"));
    } else if (item.containsKey("LokasyonX") && item.containsKey("LokasyonY")) {
      lat = normalizeCoordinate(item.get("LokasyonX"));
      lon = normalizeCoordinate(item.get("LokasyonY"));
    } else if (item.containsKey("latitude") && item.containsKey("longitude")) {
      lat = normalizeCoordinate(item.get("latitude"));
      lon = normalizeCoordinate(item.get("longitude"));
    } else if (item.containsKey("lat") && (item.containsKey("lng") || item.containsKey("lon"))) {
      lat = normalizeCoordinate(item.get("lat"));
      lon = normalizeCoordinate(item.containsKey("lng") ? item.get("lng") : item.get("lon"));
    }

    if (lon != null
        && lat != null
        && lon >= -180.0
        && lon <= 180.0
        && lat >= -90.0
        && lat <= 90.0) {
      return new double[] {lon, lat};
    }
    return null;
  }

  public static Map<String, Object> toFeatureCollection(List<Map<String, Object>> items) {
    List<Map<String, Object>> features = new ArrayList<>();
    if (items != null) {
      for (Map<String, Object> item : items) {
        double[] coords = extractCoordinates(item);
        if (coords == null) {
          continue;
        }
        Map<String, Object> geometry = new LinkedHashMap<>();
        geometry.put("type", "Point");
        geometry.put("coordinates", List.of(coords[0], coords[1]));

        Map<String, Object> feature = new LinkedHashMap<>();
        feature.put("type", "Feature");
        feature.put("geometry", geometry);
        feature.put("properties", new LinkedHashMap<>(item));
        features.add(feature);
      }
    }

    Map<String, Object> collection = new LinkedHashMap<>();
    collection.put("type", "FeatureCollection");
    collection.put("features", features);
    return collection;
  }
}
