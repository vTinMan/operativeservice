package petpro.operativeservice.main;

import io.undertow.server.HttpServerExchange;
import io.undertow.server.handlers.ExceptionHandler;
import io.undertow.util.Headers;
import petpro.operativeservice.common.Errors.BadRequestException;
import petpro.operativeservice.common.Errors.NotFoundException;

public class ErrorHandler {
    public void handleNotFound(HttpServerExchange exchange) {
        NotFoundException ex = (NotFoundException) exchange.getAttachment(ExceptionHandler.THROWABLE);
        exchange.setStatusCode(404);
        exchange.getResponseHeaders().put(Headers.CONTENT_TYPE, "text/plain");
        exchange.getResponseSender().send(ex.getMessage());
    }

    public void handleBadRequest(HttpServerExchange exchange) {
        BadRequestException ex = (BadRequestException) exchange.getAttachment(ExceptionHandler.THROWABLE);
        exchange.setStatusCode(400);
        exchange.getResponseHeaders().put(Headers.CONTENT_TYPE, "text/plain");
        exchange.getResponseSender().send(ex.getMessage());
    }
}
