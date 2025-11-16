import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class Exercicio6 {

    private static Queue<String> filaDeEspera = new LinkedList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int opcao = -1;

        System.out.println("--- 6 - Sistema de Fila de Espera (Clínica) ---");

        while (opcao != 0) {
            System.out.println("\nEscolha uma opção:");
            System.out.println("1. Adicionar Paciente (Entrar na Fila)");
            System.out.println("2. Chamar Próximo Paciente (Remover da Fila)");
            System.out.println("3. Exibir Fila de Espera");
            System.out.println("0. Sair");
            System.out.print("Opção: ");

            if (scanner.hasNextInt()) {
                opcao = scanner.nextInt();
                scanner.nextLine(); // Consumir a nova linha

                switch (opcao) {
                    case 1:
                        adicionarPaciente();
                        break;
                    case 2:
                        chamarProximoPaciente();
                        break;
                    case 3:
                        exibirFila();
                        break;
                    case 0:
                        System.out.println("Encerrando o sistema de fila.");
                        break;
                    default:
                        System.out.println("Opção inválida. Tente novamente.");
                }
            } else {
                System.out.println("Entrada inválida. Por favor, digite um número.");
                scanner.nextLine(); // Limpar o buffer
                opcao = -1; // Para continuar o loop
            }
        }
        scanner.close();
    }

    private static void adicionarPaciente() {
        System.out.print("Nome do Paciente: ");
        String nome = scanner.nextLine();
        // Adiciona o paciente ao final da fila (enqueue)
        filaDeEspera.offer(nome); 
        System.out.println("Paciente '" + nome + "' adicionado à fila.");
    }

    private static void chamarProximoPaciente() {
        if (filaDeEspera.isEmpty()) {
            System.out.println("A fila de espera está vazia.");
        } else {
            // Remove e retorna o paciente do início da fila (dequeue)
            String pacienteChamado = filaDeEspera.poll(); 
            System.out.println("Chamando o próximo paciente: " + pacienteChamado);
        }
    }

    private static void exibirFila() {
        System.out.println("\n--- Ordem de Atendimento (Fila) ---");
        if (filaDeEspera.isEmpty()) {
            System.out.println("Nenhum paciente na fila.");
        } else {
            // O método toString de Queue exibe a ordem correta
            System.out.println("Fila: " + filaDeEspera);
            System.out.println("Próximo a ser atendido: " + filaDeEspera.peek());
        }
    }
}
