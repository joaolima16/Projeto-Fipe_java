package org.example.service;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import org.example.dto.VehicleRespondeDTO;
import org.example.models.Brand;
import org.example.models.Vehicle;

import java.lang.reflect.Type;
import java.net.http.HttpClient;
import java.util.Collections;
import java.util.List;


public class BrandService {
    private final ApiConsume apiConsume;
    private static final Gson gson = new Gson();
    public BrandService(){
        HttpClient client = HttpClient.newHttpClient();
        this.apiConsume = new ApiConsume(client);
    }
    public List<Brand> getBrands(String typeVehicle){

        String url = "https://parallelum.com.br/fipe/api/v1/"+typeVehicle+"/marcas";
        String data = apiConsume.getData(url);
        if (data == null) {
            return Collections.emptyList();
        }
        Type typeList = new TypeToken<List<Brand>>(){}.getType();
        return gson.fromJson(data, typeList);
    }
    public List<Vehicle> getVehiclesByBrand(int codeBrand, String typeVehicle){
        String url = "https://parallelum.com.br/fipe/api/v1/"+typeVehicle+"/marcas/"+codeBrand+"/modelos";
        String data = apiConsume.getData(url);
        if (data == null) {
            return Collections.emptyList();
        }
        VehicleRespondeDTO vehicles = gson.fromJson(data, VehicleRespondeDTO.class);
        return vehicles.getModelos();
    }
}
