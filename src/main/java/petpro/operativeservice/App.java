package petpro.operativeservice;

import petpro.operativeservice.boot.InitializerFactory;
import java.io.IOException;

public class App {
    public static void main( String[] args ) {
        try {
            var initializer = InitializerFactory.prepareGlobal();
            var starter = initializer.initialize();
            starter.start();
        } catch (IOException e) {
            System.out.println("Application start failed");
            System.out.println(e);
        }
    }
}
