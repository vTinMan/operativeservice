package petpro.operativeservice.main;

import io.undertow.server.HttpHandler;
import io.undertow.server.HttpServerExchange;
import io.undertow.util.Headers;
import io.undertow.util.HttpString;
import petpro.operativeservice.common.Errors;
import petpro.operativeservice.operativecache.CacheReader;

public class OperativeController implements HttpHandler {
    public static String PREFIX_PATH = "/operative_data/";

    private final CacheReader cacheReader;

    public OperativeController(CacheReader cacheReader) {
        this.cacheReader = cacheReader;
    }

    @Override
    public void handleRequest(final HttpServerExchange exchange) throws Exception {
        var isProperMethod = exchange.getRequestMethod().equals(HttpString.tryFromString("GET"));
        if (!isProperMethod) { throw new Errors.NotFoundException("unknown address"); }

        String path = exchange.getRequestPath();
        long id;
        try {
            id = Long.parseLong(path.replace(PREFIX_PATH, ""));
        } catch (NumberFormatException e) {
            throw new Errors.BadRequestException("id should be a number");
        }

        var data = cacheReader.get(id);
        if (data == null) { throw new Errors.NotFoundException("no record with given id"); }

        exchange.getResponseHeaders().put(Headers.CONTENT_TYPE, "application/json");
        exchange.getResponseSender().send(data.toJson());
    }
}
