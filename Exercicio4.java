import java.util.Stack;
import java.util.Scanner;

public class Exercicio4 {

    /**
     * Verifica se os parênteses em uma expressão estão corretamente balanceados usando uma Pilha.
     * @param expressao A string contendo a expressão matemática.
     * @return true se os parênteses estiverem balanceados, false caso contrário.
     */
    public static boolean verificarBalanceamento(String expressao) {
        Stack<Character> pilha = new Stack<>();
        
        for (char caractere : expressao.toCharArray()) {
            if (caractere == '(') {
                pilha.push(caractere); // Adiciona o parêntese de abertura na pilha
            } else if (caractere == ')') {
                if (pilha.isEmpty()) {
                    return false; // Encontrou um parêntese de fechamento sem um de abertura correspondente
                }
                pilha.pop(); // Remove o parêntese de abertura correspondente
            }
        }
        
        // Se a pilha estiver vazia no final, todos os parênteses foram balanceados
        return pilha.isEmpty();
    }

    public static void main(String[] args) {
        System.out.println("--- 4 - Verificação de Expressões (Balanceamento de Parênteses) ---");
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Digite a expressão para verificar: ");
        String expressao = scanner.nextLine();
        
        boolean balanceado = verificarBalanceamento(expressao);
        
        if (balanceado) {
            System.out.println("A expressão está BALANCEADA.");
        } else {
            System.out.println("A expressão está DESBALANCEADA.");
        }
        
        scanner.close();
    }
}
