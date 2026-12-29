package com.atacan.izmir.opendata.cache;

import java.time.Duration;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;

/** Thread-safe in-memory TTL cache with FIFO eviction when capacity is reached. */
public class MemoryCache implements CacheProvider {

  public static final Duration DEFAULT_TTL = Duration.ofMinutes(5);
  public static final int DEFAULT_MAX_ITEMS = 500;

  private final Duration defaultTtl;
  private final int maxItems;
  private final Map<String, CacheEntry> store = new LinkedHashMap<>();

  public MemoryCache() {
    this(DEFAULT_TTL, DEFAULT_MAX_ITEMS);
  }

  public MemoryCache(Duration defaultTtl, int maxItems) {
    this.defaultTtl =
        (defaultTtl != null && !defaultTtl.isNegative() && !defaultTtl.isZero())
            ? defaultTtl
            : DEFAULT_TTL;
    this.maxItems = maxItems > 0 ? maxItems : DEFAULT_MAX_ITEMS;
  }

  @Override
  public synchronized <T> Optional<T> get(String key, Class<T> type) {
    CacheEntry entry = store.get(key);
    if (entry == null) {
      return Optional.empty();
    }
    if (System.currentTimeMillis() > entry.expiresAtMs()) {
      store.remove(key);
      return Optional.empty();
    }
    if (!type.isInstance(entry.value())) {
      return Optional.empty();
    }
    return Optional.of(type.cast(entry.value()));
  }

  @Override
  public void put(String key, Object value) {
    put(key, value, defaultTtl);
  }

  @Override
  public synchronized void put(String key, Object value, Duration ttl) {
    Duration effectiveTtl =
        (ttl != null && !ttl.isNegative() && !ttl.isZero()) ? ttl : defaultTtl;
    long expiresAtMs = System.currentTimeMillis() + effectiveTtl.toMillis();

    if (store.size() >= maxItems && !store.containsKey(key)) {
      Iterator<String> it = store.keySet().iterator();
      if (it.hasNext()) {
        it.next();
        it.remove();
      }
    }
    store.put(key, new CacheEntry(value, expiresAtMs));
  }

  @Override
  public synchronized void remove(String key) {
    store.remove(key);
  }

  @Override
  public synchronized void clear() {
    store.clear();
  }

  @Override
  public synchronized int size() {
    long now = System.currentTimeMillis();
    store.entrySet().removeIf(e -> now > e.getValue().expiresAtMs());
    return store.size();
  }

  private record CacheEntry(Object value, long expiresAtMs) {}
}
