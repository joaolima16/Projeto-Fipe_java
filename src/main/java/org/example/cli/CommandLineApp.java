package org.example.cli;

import org.example.models.Brand;
import org.example.service.ApiConsume;
import org.example.service.BrandService;

import java.net.http.HttpClient;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CommandLineApp {
    private final BrandService brandService;
    protected String typeVehicle;
    public CommandLineApp(){
        this.brandService = new BrandService();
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

        System.out.println("Seleciona a marca dos veiculos desejada pelo código");
        int codeBrand = reader.readValue();
        brandService.getVehiclesByBrand(codeBrand, typeVehicle);
    }
}
