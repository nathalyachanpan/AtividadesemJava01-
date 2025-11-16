import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.HashSet;

public class Exercicio2 {

    /**
     * Remove elementos duplicados de uma lista de usuários (ArrayList).
     * O método utiliza um HashSet para garantir a unicidade dos elementos.
     * @param lista A lista de strings (usuários) com possíveis duplicatas.
     * @return Uma nova lista com apenas elementos únicos.
     */
    public static List<String> removerDuplicados(List<String> lista) {
        // Um HashSet armazena apenas elementos únicos.
        Set<String> setUnico = new HashSet<>(lista);
        
        // Retorna uma nova ArrayList baseada no Set (que não tem duplicatas).
        return new ArrayList<>(setUnico);
    }

    public static void main(String[] args) {
        System.out.println("--- 2 - Remoção de Elementos Duplicados ---");
        
        List<String> usuariosComDuplicatas = new ArrayList<>(Arrays.asList(
            "Alice", 
            "Bob", 
            "Charlie", 
            "Alice", 
            "David", 
            "Bob",
            "Eve"
        ));
        
        System.out.println("Lista Original com Duplicatas: " + usuariosComDuplicatas);
        
        List<String> usuariosSemDuplicatas = removerDuplicados(usuariosComDuplicatas);
        
        System.out.println("Lista Sem Duplicatas: " + usuariosSemDuplicatas);
    }
}
