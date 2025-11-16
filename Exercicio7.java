import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class Exercicio7 {

    public static void main(String[] args) {
        System.out.println("--- 7 - Ordem de Chegada e Saída (Fila) ---");
        Scanner scanner = new Scanner(System.in);
        Queue<String> filaClientes = new LinkedList<>();
        
        System.out.println("Simulação de Clientes em uma Fila de Atendimento.");
        
        // 1. Simulação da Ordem de Chegada
        System.out.println("\n--- Ordem de Chegada (Entrada) ---");
        String[] nomes = {"Cliente A", "Cliente B", "Cliente C", "Cliente D", "Cliente E"};
        for (String nome : nomes) {
            filaClientes.offer(nome); // Adiciona ao final da fila
            System.out.println("Chegou: " + nome);
        }
        
        System.out.println("\nFila atual: " + filaClientes);
        
        // 2. Simulação da Ordem de Saída (Atendimento)
        System.out.println("\n--- Ordem de Saída (Atendimento) ---");
        while (!filaClientes.isEmpty()) {
            String clienteAtendido = filaClientes.poll(); // Remove do início da fila
            System.out.println("Atendido e Saiu: " + clienteAtendido);
        }
        
        System.out.println("\nFila final: " + filaClientes);
        System.out.println("Todos os clientes foram atendidos.");
        
        scanner.close();
    }
}
