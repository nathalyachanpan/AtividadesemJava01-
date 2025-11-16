import java.util.Arrays;

public class Exercicio10 {

    /**
     * Implementação do algoritmo Bubble Sort para ordenar um array de inteiros
     * em ordem decrescente.
     * @param arr O array de inteiros a ser ordenado.
     */
    public static void bubbleSortDecrescente(int[] arr) {
        int n = arr.length;
        // Percorre todo o array
        for (int i = 0; i < n - 1; i++) {
            // Últimos i elementos já estão no lugar (maiores)
            for (int j = 0; j < n - i - 1; j++) {
                // Compara elementos adjacentes
                // Para ordem decrescente, se o elemento atual for MENOR que o próximo, troca
                if (arr[j] < arr[j + 1]) {
                    // Troca arr[j] e arr[j+1]
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    public static void main(String[] args) {
        System.out.println("--- 10 - Implementação de Algoritmo de Ordenação (Bubble Sort Decrescente) ---");
        
        // Simulação de vendas de produtos (números representam a quantidade de vendas)
        int[] vendas = {150, 45, 220, 80, 300, 10};
        
        System.out.println("Vendas Originais (Popularidade): " + Arrays.toString(vendas));
        
        // Ordena o array de vendas em ordem decrescente
        bubbleSortDecrescente(vendas);
        
        System.out.println("Vendas Ordenadas (Mais Populares Primeiro): " + Arrays.toString(vendas));
        System.out.println("O produto com 300 vendas é o mais popular.");
    }
}
