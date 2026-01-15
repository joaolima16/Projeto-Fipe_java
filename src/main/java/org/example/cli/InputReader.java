package org.example.cli;

import java.util.Scanner;

public class InputReader {
    public int readValue(){
        Scanner scanner = new Scanner(System.in);
        if(!scanner.hasNext()) {
            System.out.println("Valor invalido");
            scanner.next();
        }
        return scanner.nextInt();
    }
}
