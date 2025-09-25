package Arrays.Matrizes;

import java.util.Scanner;

public class Matriz06 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int [][] numeros = new int [3][3];

        for (int i=0; i<numeros.length; i++){
            for (int j=0; j<numeros.length; j++){

                System.out.println("Entre com o valor da [" + i+","+j+"]");
                numeros[i][j] = scanner.nextInt();
            }
        }

        int qtdPares = 0;
        int qtsImpares=0;
        for( int i=0 ; i< numeros.length; i++){
            for (int j=0; j<numeros[i].length; j++){

                if (numeros[i][j] % 2 ==0){
                    qtdPares++;
                } else {
                    qtsImpares++;
                }

            }
        }
             for (int i=0; i<numeros.length; i++){
                 for (int j=0; j<numeros[i].length; j++){
                     System.out.println(numeros[i][j]+ " ");

                 }
                 System.out.println(" Pares = " + qtdPares);
                 System.out.println(" Impares = "+qtsImpares);
             }
        }
    }
