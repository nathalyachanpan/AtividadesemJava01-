import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Exercicio8 {

    /**
     * Conta a frequência de cada palavra em uma frase usando um HashMap.
     * @param frase A string de entrada.
     * @return Um Map onde a chave é a palavra e o valor é a frequência.
     */
    public static Map<String, Integer> contarFrequenciaPalavras(String frase) {
        Map<String, Integer> frequencia = new HashMap<>();
        
        // 1. Limpar e normalizar a frase: remover pontuação e converter para minúsculas
        String fraseLimpa = frase.toLowerCase().replaceAll("[^a-z\\s]", "");
        
        // 2. Dividir a frase em palavras
        String[] palavras = fraseLimpa.split("\\s+");
        
        // 3. Contar a frequência
        for (String palavra : palavras) {
            if (!palavra.isEmpty()) {
                // getOrDefault: se a palavra já estiver no mapa, pega o valor e soma 1; 
                // se não estiver, usa 0 como valor padrão e soma 1.
                frequencia.put(palavra, frequencia.getOrDefault(palavra, 0) + 1);
            }
        }
        
        return frequencia;
    }

    public static void main(String[] args) {
        System.out.println("--- 8 - Contagem de Palavras com HashMap ---");
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Digite a frase para análise:");
        String frase = scanner.nextLine();
        
        Map<String, Integer> resultado = contarFrequenciaPalavras(frase);
        
        System.out.println("\n--- Frequência de Palavras ---");
        for (Map.Entry<String, Integer> entry : resultado.entrySet()) {
            System.out.println("'" + entry.getKey() + "': " + entry.getValue() + " vezes");
        }
        
        scanner.close();
    }
}
