package petpro.operativeservice.dataloading;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.mock;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;

import org.junit.jupiter.api.Test;

import petpro.operativeservice.networking.DataFetcher;
import petpro.operativeservice.operativecache.CacheStorage;

public class CacheRefresherTest {
    @Test
    void loadDataTest() throws Exception {
        File file = new File("src/test/resources/data_example.csv");
        var fetcher = mock(DataFetcher.class);
        doReturn(new InputStreamReader(new FileInputStream(file))).when(fetcher).call(null);

        CacheStorage cacheStorage = new CacheStorage();
        var cacheRefresher = new CacheRefresher(cacheStorage, fetcher);

        cacheRefresher.loadData();
        assertEquals("1,name1,kind1,10,active,2021-12-11T10:00,2021-12-12T10:00", cacheRefresher.getCacheStorage().get(1));
    }
}
