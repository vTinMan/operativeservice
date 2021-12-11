package petpro.operativeservice.boot;

import io.undertow.Undertow;
import io.undertow.server.handlers.ExceptionHandler;
import io.undertow.server.handlers.PathHandler;
import petpro.operativeservice.common.Errors;
import petpro.operativeservice.dataloading.CacheManager;
import petpro.operativeservice.dataloading.CacheManagerFactory;
import petpro.operativeservice.main.ErrorHandler;
import petpro.operativeservice.main.OperativeController;
import petpro.operativeservice.main.VersionController;

import java.util.Properties;

public class Initializer {
    private final Properties properties;
    private Undertow server;
    private CacheManager cacheManager;
    private Starter starter;

    Initializer(Properties properties) {
        this.properties = properties;
    }

    public Starter initialize() {
        this.cacheManager = CacheManagerFactory.build(properties);

        var pathHandler = new PathHandler();
        pathHandler.addPrefixPath(OperativeController.PREFIX_PATH, new OperativeController(cacheManager.createReader()));
        pathHandler.addExactPath(VersionController.PATH, new VersionController(cacheManager.createReader()));
        var commonHandler = new ExceptionHandler(pathHandler);
        var errHandler = new ErrorHandler();
        commonHandler.addExceptionHandler(Errors.NotFoundException.class, errHandler::handleNotFound);
        commonHandler.addExceptionHandler(Errors.BadRequestException.class, errHandler::handleBadRequest);
        server = Undertow.builder().addHttpListener((Integer) properties.getOrDefault("port", 8080),
                                                    (String) properties.getOrDefault("authority", "localhost"))
                                   .setHandler(commonHandler)
                                   .build();
        this.starter = new Starter(server, cacheManager);
        return starter;
    }
}
