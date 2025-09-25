package Arrays.Matrizes;

import java.util.InputMismatchException; // Importar para tratamento de entrada inválida
import java.util.Scanner;

public class Matriz07 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        // Matriz para armazenar compromissos: [dias][horas]
        // Dias: 0 a 30 (para representar 1 a 31)
        // Horas: 0 a 23 (para representar 00h a 23h)
        String[][] compromissos = new String[31][24];

        boolean sair = false;
        int opcao;

        // Bloco try-finally para garantir que o scanner seja fechado
        try {
            while (!sair) {
                System.out.println("-------------------------------------");
                System.out.println("Digite 1 para adicionar compromisso");
                System.out.println("Digite 2 para verificar compromisso");
                System.out.println("Digite 0 para sair");
                System.out.println("-------------------------------------");

                opcao = scanner.nextInt();
                // Consumir a quebra de linha após nextInt() para evitar problemas com nextLine()
                scanner.nextLine();

                if (opcao == 1) { // Adicionar compromisso
                    int dia = 0;
                    int hora = 0;

                    // Valida e obtém o dia
                    dia = obterDiaValido(scanner);
                    // Valida e obtém a hora
                    hora = obterHoraValida(scanner);

                    // Acessa a posição correta da matriz (subtrai 1 do dia para índice 0-30)
                    System.out.println("Digite o compromisso:");
                    compromissos[dia - 1][hora] = scanner.nextLine(); // Usa nextLine para múltiplas palavras
                    System.out.println("Compromisso adicionado com sucesso!");

                } else if (opcao == 2) { // Verificar compromisso
                    int dia = 0;
                    int hora = 0;

                    // Valida e obtém o dia
                    dia = obterDiaValido(scanner);
                    // Valida e obtém a hora
                    hora = obterHoraValida(scanner);

                    // Acessa a posição correta da matriz
                    String compromisso = compromissos[dia - 1][hora];
                    if (compromisso != null && !compromisso.isEmpty()) {
                        System.out.println("O compromisso agendado para " + dia + "h " + hora + " é: " + compromisso);
                    } else {
                        System.out.println("Nenhum compromisso agendado para " + dia + "h " + hora + ".");
                    }

                } else if (opcao == 0) { // Sair do programa
                    sair = true;
                    System.out.println("Saindo do programa. Até logo!");
                } else {
                    System.out.println("Opção inválida, digite novamente.");
                }
            }
        } catch (InputMismatchException e) {
            System.err.println("Erro de entrada: Por favor, digite apenas números.");
        } finally {
            scanner.close(); // Garante que o scanner seja fechado
        }
    }

    // --- Métodos Auxiliares para Reuso de Código ---

    // Método para obter um dia válido do usuário
    private static int obterDiaValido(Scanner scanner) {
        int dia = 0;
        boolean diaValido = false;
        while (!diaValido) {
            System.out.println("Digite o dia do compromisso (1-31):");
            if (scanner.hasNextInt()) { // Verifica se a entrada é um inteiro
                dia = scanner.nextInt();
                if (dia > 0 && dia <= 31) {
                    diaValido = true;
                } else {
                    System.out.println("Dia inválido. Digite um dia entre 1 e 31.");
                }
            } else {
                System.out.println("Entrada inválida. Digite um número para o dia.");
                scanner.next(); // Consumir a entrada inválida para evitar loop infinito
            }
        }
        scanner.nextLine(); // Consumir a quebra de linha
        return dia;
    }

    // Método para obter uma hora válida do usuário
    private static int obterHoraValida(Scanner scanner) {
        int hora = 0;
        boolean horaValida = false;
        while (!horaValida) {
            System.out.println("Digite a hora do compromisso (0-23):");
            if (scanner.hasNextInt()) { // Verifica se a entrada é um inteiro
                hora = scanner.nextInt();
                if (hora >= 0 && hora <= 23) { // Horas de 0 a 23
                    horaValida = true;
                } else {
                    System.out.println("Hora inválida. Digite uma hora entre 0 e 23.");
                }
            } else {
                System.out.println("Entrada inválida. Digite um número para a hora.");
                scanner.next(); // Consumir a entrada inválida
            }
        }
        scanner.nextLine(); // Consumir a quebra de linha
        return hora;
    }
}