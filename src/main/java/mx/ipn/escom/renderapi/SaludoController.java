package mx.ipn.escom.renderapi;

import java.time.LocalDateTime;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class SaludoController {

    @GetMapping("/saludo")
    public Map<String, String> saludo() {
        return Map.of(
                "mensaje", "API Spring Boot desplegada correctamente en Render",
                "alumno", "Arroyo Mendoza Jesus David",
                "grupo", "7CM3"
        );
    }

    @GetMapping("/estado")
    public Map<String, String> estado() {
        return Map.of(
                "estatus", "OK",
                "fecha", LocalDateTime.now().toString()
        );
    }
}
