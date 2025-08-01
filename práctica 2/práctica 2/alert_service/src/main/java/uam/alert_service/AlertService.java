package uam.alert_service;

import org.springframework.stereotype.Service;

@Service
public class AlertService {

    public String generarAlerta(SensorReading lectura) {
        if (lectura.getValor() > 35.0) {
            return "Temperatura ALTA en " + lectura.getBarrio() + " -> " + lectura.getValor() + "°C";
        } else {
            return "Temperatura normal en " + lectura.getBarrio() + ": " + lectura.getValor() + "°C";
        }
    }
}
