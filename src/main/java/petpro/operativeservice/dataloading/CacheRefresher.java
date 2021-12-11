package petpro.operativeservice.dataloading;

import org.jboss.logging.Logger;
import petpro.operativeservice.networking.DataFetcher;
import petpro.operativeservice.operativecache.CacheStorage;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class CacheRefresher {
    private final CacheStorage cacheStorage;
    private final DataFetcher dataFetcher;
    private final Logger log;

    CacheRefresher(CacheStorage cacheStorage, DataFetcher dataFetcher){
        this.cacheStorage = cacheStorage;
        this.dataFetcher = dataFetcher;
        this.log = Logger.getLogger(CacheRefresher.class.getName());
    }

    public CacheStorage getCacheStorage() {
        return cacheStorage;
    }

    public void loadData() {
        try {
            InputStreamReader instream = dataFetcher.call(cacheStorage.getUpdatedAt());
            BufferedReader in = new BufferedReader(instream);
            String sdata;
            while ((sdata = in.readLine()) != null) {
                long id = Long.parseLong(sdata.substring(0, sdata.indexOf(',')));
                cacheStorage.put(id, sdata);
            }
            cacheStorage.refreshUpdatedAt();
            log.info("data loaded successfully");
        } catch (Exception e) {
            log.error("loading failed: " + e);
        }
    }
}
