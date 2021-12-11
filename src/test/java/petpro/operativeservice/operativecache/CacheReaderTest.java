package petpro.operativeservice.operativecache;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.time.LocalDateTime;

import org.junit.jupiter.api.Test;

import petpro.operativeservice.common.OperativeData;

public class CacheReaderTest {
    @Test
    void getTest() throws FileNotFoundException, IOException {
        var storage = new CacheStorage();
        String sdata;
        File file = new File("src/test/resources/data_example.csv");
        try (Reader in = new InputStreamReader(new FileInputStream(file));
             BufferedReader br = new BufferedReader(in)) {
            sdata = br.readLine();
        }
        storage.put(1, sdata);

        var reader = new CacheReader(storage);
        String[] data = sdata.split(",");
        var odata = new OperativeData(1L,
                                      data[1],
                                      data[2],
                                      Integer.parseInt(data[3]),
                                      data[4],
                                      LocalDateTime.parse(data[5]),
                                      LocalDateTime.parse(data[6]));
        assertEquals(reader.get(1), odata);
    }
}
