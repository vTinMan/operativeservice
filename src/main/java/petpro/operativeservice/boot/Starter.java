package petpro.operativeservice.boot;

import io.undertow.Undertow;
import petpro.operativeservice.dataloading.CacheManager;

public class Starter {
    private Undertow server;
    private CacheManager cacheManager;

    Starter(Undertow server, CacheManager cacheManager) {
        this.server = server;
        this.cacheManager = cacheManager;
    }

    public void start() {
        cacheManager.getCacheRefresher().loadData();
        server.start();
        server.getWorker().run(cacheManager::updateProcess);
    }
}
