package Loop;

import java.util.Scanner;

public class Exer02 {
    public static void main (String[] args){
        int num;
        double media;
        int soma = 0;

        Scanner scanner =new Scanner(System.in);

        for (int i=0; i<5; i++){

            System.out.println("Digite um número: ");
            num = scanner.nextInt();

            soma +=num;
        }
        media =soma/5;
        System.out.println("Soma: "+soma);
        System.out.println("Media: "+media);
    }
}
