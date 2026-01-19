package org.example.service;

import com.google.gson.Gson;
import org.example.dto.VehicleRespondeDTO;
import org.example.models.Vehicle;

import java.net.http.HttpClient;
import java.util.Collections;
import java.util.List;

public class VehicleService {
    private final ApiConsume apiConsume;
    private static final Gson gson = new Gson();

    public VehicleService() {
        HttpClient client = HttpClient.newHttpClient();
        this.apiConsume = new ApiConsume(client);
    }
    public List<Vehicle> getModelsByVehicle(int codeVehicle, String typeVehicle){
        String url = "https://parallelum.com.br/fipe/api/v1/"+typeVehicle+"/marcas/"+codeVehicle+"/modelos";
        String data = apiConsume.getData(url);
        VehicleRespondeDTO vehicles = gson.fromJson(data, VehicleRespondeDTO.class);
        return vehicles.getModelos();
    }
//    public List<Vehicle> getVehiclesByYear(int codeVehicle, String typeVehicle){
//        String url = "https://parallelum.com.br/fipe/api/v1/carros/marcas/59/modelos/5940/anos";
//        String data = apiConsume.getData(url);
//        VehicleRespondeDTO vehicles = gson.fromJson(data, VehicleRespondeDTO.class);
//        return vehicles.getModelos();
//    }
}
