package mx.ipn.escom.renderapi;

import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/")
    public Map<String, String> inicio() {
        return Map.of(
                "mensaje", "API Spring Boot activa en Render",
                "endpointSaludo", "/api/saludo",
                "endpointEstado", "/api/estado"
        );
    }
}
