package petpro.operativeservice.operativecache;

import java.time.LocalDateTime;
import petpro.operativeservice.common.OperativeData;

public class CacheReader {
    private final CacheStorage storage;

    public CacheReader(CacheStorage storage) {
        this.storage = storage;
    }

    public LocalDateTime getCacheUpdatedAt() {
        return storage.getUpdatedAt();
    }

    public OperativeData get(long id) {
        var rawData = storage.get(id);
        if (rawData == null) { return null; }

        String[] data = rawData.split(",");
        return new OperativeData(id,
                                 data[1],
                                 data[2],
                                 Integer.parseInt(data[3]),
                                 data[4],
                                 LocalDateTime.parse(data[5]),
                                 LocalDateTime.parse(data[6]));
    }
}
