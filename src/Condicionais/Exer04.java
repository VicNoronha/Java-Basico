package Condicionais;

import java.util.Scanner;

public class Exer04 {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        System.out.println("Entre com uma letra ");
        String input = scan.next();

        switch (input){
            // No java atual precisamos colocar a letra maiú scula e
            // e minúscula para fazer a comparação?
            case "a":
            case "e":
            case "i":
            case "o":
            case "u": System.out.println("vogal"); break;
            default:System.out.println("Consoante");

        }
    }
}