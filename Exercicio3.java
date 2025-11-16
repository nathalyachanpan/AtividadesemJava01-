import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Exercicio3 {

    /**
     * Mescla duas listas intercalando seus elementos.
     * @param lista1 A primeira lista de convidados.
     * @param lista2 A segunda lista de convidados.
     * @return Uma nova lista com os elementos de lista1 e lista2 intercalados.
     */
    public static List<String> mesclarListas(List<String> lista1, List<String> lista2) {
        List<String> listaMesclada = new ArrayList<>();
        
        // Encontra o tamanho da maior lista para garantir que todos os elementos sejam processados
        int tamanhoMaximo = Math.max(lista1.size(), lista2.size());
        
        for (int i = 0; i < tamanhoMaximo; i++) {
            // Adiciona o elemento da lista 1, se existir
            if (i < lista1.size()) {
                listaMesclada.add(lista1.get(i));
            }
            // Adiciona o elemento da lista 2, se existir
            if (i < lista2.size()) {
                listaMesclada.add(lista2.get(i));
            }
        }
        
        return listaMesclada;
    }

    public static void main(String[] args) {
        System.out.println("--- 3 - Mesclar Listas Intercalando ---");
        
        List<String> convidadosA = new ArrayList<>(Arrays.asList("Ana", "Carlos", "Eva", "Felipe"));
        List<String> convidadosB = new ArrayList<>(Arrays.asList("Bruno", "Diana", "Gabriel"));
        
        System.out.println("Lista A: " + convidadosA);
        System.out.println("Lista B: " + convidadosB);
        
        List<String> listaFinal = mesclarListas(convidadosA, convidadosB);
        
        System.out.println("Lista Mesclada e Intercalada: " + listaFinal);
    }
}
