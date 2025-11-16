import java.util.HashMap;
import java.util.Map;

public class Exercicio9 {

    /**
     * Mescla dois Mapas (HashMaps) de produtos.
     * Em caso de conflito de chaves (produtos com o mesmo nome), 
     * a quantidade do produto no mapa 2 é somada à quantidade do mapa 1.
     * @param mapa1 O mapa base (inventário principal).
     * @param mapa2 O mapa a ser mesclado (inventário secundário).
     * @return Um novo mapa contendo a mescla dos dois.
     */
    public static Map<String, Integer> mesclarMapas(Map<String, Integer> mapa1, Map<String, Integer> mapa2) {
        // Cria uma cópia do mapa 1 para ser o resultado da mescla
        Map<String, Integer> mapaMesclado = new HashMap<>(mapa1);
        
        // Itera sobre o mapa 2
        for (Map.Entry<String, Integer> entry : mapa2.entrySet()) {
            String produto = entry.getKey();
            int quantidade2 = entry.getValue();
            
            // Verifica se o produto já existe no mapa mesclado
            if (mapaMesclado.containsKey(produto)) {
                // Conflito: soma as quantidades
                int quantidade1 = mapaMesclado.get(produto);
                mapaMesclado.put(produto, quantidade1 + quantidade2);
                System.out.println("Conflito resolvido para '" + produto + "': " + quantidade1 + " + " + quantidade2 + " = " + mapaMesclado.get(produto));
            } else {
                // Não há conflito: apenas adiciona o produto
                mapaMesclado.put(produto, quantidade2);
            }
        }
        
        return mapaMesclado;
    }

    public static void main(String[] args) {
        System.out.println("--- 9 - Mesclar Mapas (Inventário) ---");
        
        // Inventário da Loja Principal
        Map<String, Integer> inventarioPrincipal = new HashMap<>();
        inventarioPrincipal.put("Camiseta", 50);
        inventarioPrincipal.put("Calça Jeans", 30);
        inventarioPrincipal.put("Meia", 100);
        
        // Inventário do Depósito Secundário
        Map<String, Integer> inventarioSecundario = new HashMap<>();
        inventarioSecundario.put("Camiseta", 20); // Conflito
        inventarioSecundario.put("Sapato", 15);
        inventarioSecundario.put("Calça Jeans", 10); // Conflito
        
        System.out.println("Inventário Principal: " + inventarioPrincipal);
        System.out.println("Inventário Secundário: " + inventarioSecundario);
        
        Map<String, Integer> inventarioTotal = mesclarMapas(inventarioPrincipal, inventarioSecundario);
        
        System.out.println("\nInventário Total Mesclado: " + inventarioTotal);
    }
}
