package org.example.dto;

import org.example.models.Vehicle;

import java.util.List;

public class VehicleRespondeDTO {
    private List<Vehicle> modelos;

    public List<Vehicle> getModelos() {
        return modelos;
    }

    public void setModelos(List<Vehicle> modelos) {
        this.modelos = modelos;
    }
}
