package petpro.operativeservice.operativecache;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

public class CacheStorage {
    private final Map<Long, String> cacheData;
    private LocalDateTime updatedAt;

    {
        cacheData = new HashMap<>();
    }

    public void refreshUpdatedAt() {
        updatedAt = LocalDateTime.now();
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public String get(long id) {
        return cacheData.get(id);
    }

    public void put(long id, String data) {
        cacheData.put(id, data);
    }
}
