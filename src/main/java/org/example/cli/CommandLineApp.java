package org.example.cli;

import org.example.models.Brand;
import org.example.models.Vehicle;
import org.example.service.ApiConsume;
import org.example.service.BrandService;
import org.example.service.VehicleService;

import java.net.http.HttpClient;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CommandLineApp {
    private final BrandService brandService;
    private final VehicleService vehicleService;
    protected String typeVehicle;
    public CommandLineApp(){

        this.brandService = new BrandService();
        this.vehicleService = new VehicleService();
    }

    public void start(){
        InputReader reader = new InputReader();

        System.out.println("Sistema de consulta de veiculos");
        System.out.println("Selecione uma opção");
        System.out.println(" 1 - Carro ");
        System.out.println(" 2 - Caminhão ");
        System.out.println(" 3 - Moto ");

        int typeOption = reader.readValue();
            switch (typeOption){
                case 1:
                    typeVehicle = "carros";
                    break;
                case 2:
                    typeVehicle = "caminhoes";
                    break;
                case 3:
                    typeVehicle = "motos";
                    break;
                default:
                    System.out.println("opção invalida");
                    return;
            }
        List<Brand> brands = brandService.getBrands(typeVehicle);
        if (brands.isEmpty()) {
            System.out.println("Nenhuma marca encontrada.");
            return;
        }
        brands.forEach(System.out::println);

        System.out.println("Selecione a marca dos veiculos desejada pelo código");
        int codeBrand = reader.readValue();
        List<Vehicle> vehicles = brandService.getVehiclesByBrand(codeBrand, typeVehicle);
        vehicles.forEach(System.out::println);

        System.out.println("Digite a opção desejada");
        System.out.println("1 - Listar modelos do veiculo");
        System.out.println("2 - Listar anos de lançamento do veiculos");
        List<Vehicle> modelsVehicle;

        int choiceVehicle = reader.readValue();
        switch (choiceVehicle){
            case 1:
                modelsVehicle = vehicleService.getModelsByVehicle(codeBrand, typeVehicle);
                break;
//            case 2:
//                modelsVehicle = vehicleService.getVehiclesByYear(codeBrand, typeVehicle);
//                break;
            default:
                System.out.println("Opção invalida");
                return ;
        }
        modelsVehicle.forEach(System.out::println);


    }
}
