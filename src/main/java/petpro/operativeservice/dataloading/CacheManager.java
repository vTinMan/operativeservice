package petpro.operativeservice.dataloading;

import org.jboss.logging.Logger;
import petpro.operativeservice.operativecache.CacheReader;
import petpro.operativeservice.operativecache.CacheStorage;

public class CacheManager {
    private final CacheStorage cacheStorage;
    private final CacheRefresher cacheRefresher;
    private final int timeout;
    private final Logger log;

    CacheManager(CacheStorage cacheStorage, CacheRefresher cacheRefresher, int timeout){
        this.cacheStorage = cacheStorage;
        this.cacheRefresher = cacheRefresher;
        this.timeout = timeout;
        this.log = Logger.getLogger(CacheManager.class.getName());
    }

    CacheManager(CacheStorage cacheStorage, CacheRefresher cacheRefresher) {
        this(cacheStorage, cacheRefresher, 330);
    }

    public CacheStorage getCacheStorage() {
        return cacheStorage;
    }

    public CacheRefresher getCacheRefresher() {
        return cacheRefresher;
    }

    public CacheReader createReader() {
        return new CacheReader(cacheStorage);
    }

    public void updateProcess() {
        try {
            while(true) {
                cacheRefresher.loadData();
                Thread.sleep(timeout);
            }
        } catch (InterruptedException e) {
            log.fatal("cache update process failed");
        }
    }
}
