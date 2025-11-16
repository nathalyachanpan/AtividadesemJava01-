import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Stack;

public class Exercicio5 {

    /**
     * Inverte a ordem dos elementos de uma lista utilizando uma Pilha.
     * @param lista A lista de strings a ser invertida.
     * @return Uma nova lista com os elementos na ordem inversa.
     */
    public static List<String> inverterListaComPilha(List<String> lista) {
        Stack<String> pilha = new Stack<>();
        
        // 1. Empilha todos os elementos da lista
        for (String elemento : lista) {
            pilha.push(elemento);
        }
        
        List<String> listaInvertida = new ArrayList<>();
        
        // 2. Desempilha os elementos para a nova lista (eles sairão na ordem inversa)
        while (!pilha.isEmpty()) {
            listaInvertida.add(pilha.pop());
        }
        
        return listaInvertida;
    }

    public static void main(String[] args) {
        System.out.println("--- 5 - Inversão de Lista com Pilha ---");
        
        List<String> produtos = new ArrayList<>(Arrays.asList(
            "Teclado", 
            "Mouse", 
            "Monitor", 
            "Webcam"
        ));
        
        System.out.println("Lista de Produtos Original: " + produtos);
        
        List<String> produtosInvertidos = inverterListaComPilha(produtos);
        
        System.out.println("Lista de Produtos Invertida (Ordem de Visualização): " + produtosInvertidos);
    }
}
