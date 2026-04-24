import java.util.ArrayList;
import java.util.List;

/**
 * Classe principal para testar o polimorfismo com animais
 */
public class Main {
    public static void main(String[] args) {
        // Criar lista de animais
        List<Animal> animais = new ArrayList<>();
        
        // Adicionar diferentes animais à lista
        animais.add(new Cachorro("Rex"));
        animais.add(new Gato("Mimi"));
        animais.add(new Cachorro("Bolt"));
        animais.add(new Gato("Felix"));
        animais.add(new Cachorro("Thor"));
        
        System.out.println("=== Animais Emitindo Sons ===");
        System.out.println();
        
        // Percorrer a lista e chamar emitirSom() para cada animal
        for (Animal animal : animais) {
            animal.emitirSom();
        }
        
        System.out.println();
        System.out.println("=== Demonstração de Polimorfismo ===");
        System.out.println("Total de animais: " + animais.size());
    }
}
