package petpro.operativeservice.networking;

import java.net.HttpURLConnection;
import java.io.InputStreamReader;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.time.LocalDateTime;
import java.util.Properties;

public class DataFetcher {
    private final Properties sourceUriProperties;

    public DataFetcher(Properties sourceUriProperties) {
        this.sourceUriProperties = sourceUriProperties;
    }

    public InputStreamReader call(LocalDateTime after) throws Exception {
        URL url = buildURL(after);
        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        con.setRequestMethod("GET");
        return new InputStreamReader(con.getInputStream());
    }

    private URL buildURL(LocalDateTime after) throws URISyntaxException, MalformedURLException {
        String scheme = sourceUriProperties.getProperty("authorityScheme", "http");
        String authority = sourceUriProperties.getProperty("dataSourceAuthority", "localhost");
        String path = sourceUriProperties.getProperty("dataSourcePath");
        String query = "";
        if (after != null) {
            query = query + "after=" + after;
        }
        var uri = new URI(scheme, authority, path, query, null);
        return uri.toURL();
    }
}
