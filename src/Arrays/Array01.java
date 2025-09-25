package Arrays;

public class Array01 {

    public static void main(String[] args) {

        double tempDia001 = 31.3;
        double tempDia002 = 32;
        double tempDia003 = 33.7;
        double tempDia004 = 32.3;
        double tempDia005 = 31.3;

        double[] temperaturas = new double[365];
        temperaturas[0] = 31.3;
        temperaturas[1] = 32;
        temperaturas[2] = 33.7;
        temperaturas[3] = 32.3;
        temperaturas[4] = 31.3;

        System.out.println("O valor da temperatura do dia 1 é: " +
                temperaturas[0]);
        System.out.println("O tamanho do array "+ temperaturas.length);

        //System.out.println("Valores do array" + temperaturas);

        for (int i=0; i<temperaturas.length; i++){
            System.out.println("O valor da temperatura do dia "+ (i+1)
            + " é "+ temperaturas[i]); // Imprimiu tudo 0 nas demais posicoes
        }
        for (double temp: temperaturas){
            System.out.println(temp);
        }


    }
}
