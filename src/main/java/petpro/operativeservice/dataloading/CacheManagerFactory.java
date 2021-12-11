package petpro.operativeservice.dataloading;

import petpro.operativeservice.networking.DataFetcher;
import petpro.operativeservice.operativecache.CacheStorage;

import java.util.Properties;

public class CacheManagerFactory {
    private CacheManagerFactory() {}

    public static CacheManager build(Properties sourceProperties) {
        var cacheStorage = new CacheStorage();
        var dataFetcher = new DataFetcher(sourceProperties);
        var cacheRefresher = new CacheRefresher(cacheStorage, dataFetcher);
        return new CacheManager(cacheStorage, cacheRefresher);
    }
}
