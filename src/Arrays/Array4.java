package Arrays;

import java.util.ArrayList;
import java.util.Scanner;

public class Array4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Integer> ListaInteiros = new ArrayList<>();

        int[] vetorA = new int[15];
        int[] vetorB = new int[vetorA.length];

        for (int i = 0; i < vetorA.length; i++) {

            System.out.println("Entre com o valor da posição " + i);
            vetorA[i] = scanner.nextInt();

            vetorB[i] = vetorA[i] * vetorA[i];

        }
        System.out.println("Vetor A =  ");
        for (int i = 0; i < vetorA.length; i++) {
            System.out.println(vetorA[i] + " ");

        }

        System.out.println("Vetor B =  ");
        for (int i = 0; i < vetorB.length; i++) {
            System.out.println("  " + vetorB[i]);
        }

    }
}
