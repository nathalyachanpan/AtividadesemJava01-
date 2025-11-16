import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Exercicio1 {

    /**
     * Inverte os elementos de uma lista sem usar métodos prontos como Collections.reverse().
     * @param lista A lista de strings a ser invertida.
     * @return Uma nova lista com os elementos na ordem inversa.
     */
    public static List<String> inverterLista(List<String> lista) {
        List<String> listaInvertida = new ArrayList<>(lista.size());
        
        // Percorre a lista original do último elemento para o primeiro
        for (int i = lista.size() - 1; i >= 0; i--) {
            listaInvertida.add(lista.get(i));
        }
        
        return listaInvertida;
    }

    public static void main(String[] args) {
        System.out.println("--- 1 - Inversão de Lista ---");
        
        List<String> tarefas = new ArrayList<>(Arrays.asList(
            "Comprar pão", 
            "Estudar Java", 
            "Pagar contas", 
            "Fazer exercícios"
        ));
        
        System.out.println("Lista de Tarefas Original: " + tarefas);
        
        List<String> tarefasInvertidas = inverterLista(tarefas);
        
        System.out.println("Lista de Tarefas Invertida: " + tarefasInvertidas);
    }
}
