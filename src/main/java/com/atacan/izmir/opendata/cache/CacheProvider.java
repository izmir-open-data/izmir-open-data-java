package com.atacan.izmir.opendata.cache;

import java.time.Duration;
import java.util.Optional;

/** Cache provider abstraction for storing API responses by key. */
public interface CacheProvider {

  <T> Optional<T> get(String key, Class<T> type);

  void put(String key, Object value);

  void put(String key, Object value, Duration ttl);

  void remove(String key);

  void clear();

  int size();
}
