package uam.alert_service;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@RestController
@RequestMapping("/api/v1/alerts")
public class AlertController {

    private final AlertService alertService;
    private final List<SensorReading> alerts = Collections.synchronizedList(new ArrayList<>());

    public AlertController(AlertService alertService) {
        this.alertService = alertService;
    }

    @PostMapping
    public ResponseEntity<String> receiveAlert(@RequestBody SensorReading reading) {
        alerts.add(reading); // Guardar en memoria
        String resultado = alertService.generarAlerta(reading); // Usar lógica del servicio
        System.out.println("ALERTA: " + resultado);
        return ResponseEntity.ok(resultado);
    }

    @GetMapping
    public List<SensorReading> listAlerts() {
        return alerts;
    }
}
