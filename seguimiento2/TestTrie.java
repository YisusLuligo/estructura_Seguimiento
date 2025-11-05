package co.edu.uniquindio.genericos.genericos.seguimiento2;

public class TestTrie {
    public static void main(String[] args) {
        TrieAutocompletado trie = new TrieAutocompletado();
        System.out.println("Insertando canciones...");
        trie.insertar("Bohemian Rhapsody", "id-001");
        trie.insertar("Born to Run", "id-002");
        trie.insertar("Bohemio", "id-003");
        trie.insertar("Sol", "id-004");
        trie.insertar("Solo", "id-005");
        System.out.println("--- PRUEBAS ---");
        System.out.println("Buscando 'Bo': " + trie.buscarPrefijo("Bo"));
// Esperado: [id-001, id-002, id-003] (o en cualquier orden)
        System.out.println("Buscando 'Sol': " + trie.buscarPrefijo("Sol"));

// Esperado: [id-004, id-005]
        System.out.println("Buscando 'Solo': " + trie.buscarPrefijo("Solo"));
// Esperado: [id-005]
        System.out.println("Buscando 'X': " + trie.buscarPrefijo("X"));
// Esperado: []
    }
}
