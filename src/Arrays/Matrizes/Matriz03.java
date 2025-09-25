package Arrays.Matrizes;

import java.util.Scanner;

public class Matriz03 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println(" Qual o número de pessoas que serão entrevistadas? " );
        int numEntrevistados = scanner.nextInt();

        String [][] nomesFilhos = new String[numEntrevistados][];

        for (int i=0; i<nomesFilhos.length; i++) {

            System.out.println(" Você tem quantos filhos? ");
            int qtdFilhos = scanner.nextInt();

            nomesFilhos[i] = new String[qtdFilhos];

            for (int j = 0; j < nomesFilhos[i].length; j++) {
                System.out.println(" Digite o nome do filho   " + (j + 1));
                nomesFilhos[i][j] = scanner.next();
            }
        }

         for (int i=0; i<nomesFilhos.length; i++) {
             System.out.println(" Pessoa " + i + " tem " + nomesFilhos[i].length+ " filhos ");
             for (int j=0; j<nomesFilhos.length; j++) {
                 System.out.println(nomesFilhos[i][j]);

                }
             }
         }

    }


