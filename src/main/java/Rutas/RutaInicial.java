package Rutas;
import org.apache.camel.builder.RouteBuilder;

public class RutaInicial extends RouteBuilder {

    @Override
    public void configure() throws Exception {

        from("file:data/inbox?noop=true")
                .log("Procesando archivo: ${file:name}")
                .to("file:data/outbox");

    }
}

