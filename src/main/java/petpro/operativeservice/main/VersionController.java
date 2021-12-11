package petpro.operativeservice.main;

import io.undertow.server.HttpHandler;
import io.undertow.server.HttpServerExchange;
import io.undertow.util.Headers;
import petpro.operativeservice.operativecache.CacheReader;

public class VersionController implements HttpHandler {
    public static String PATH = "/version";

    private final CacheReader cacheReader;

    public VersionController(CacheReader cacheReader) {
        this.cacheReader = cacheReader;
    }

    @Override
    public void handleRequest(final HttpServerExchange exchange) throws Exception {
        exchange.getResponseHeaders().put(Headers.CONTENT_TYPE, "text/plain");
        exchange.getResponseSender().send("OperativeService v.0.1.0" +
                                          "\n\n\nCache updated at " + cacheReader.getCacheUpdatedAt());
    }
}
