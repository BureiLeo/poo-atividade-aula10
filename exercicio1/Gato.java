/**
 * Classe Gato - Subclasse de Animal
 * Implementa o comportamento específico do gato
 */
public class Gato extends Animal {
    
    public Gato(String nome) {
        super(nome);
    }
    
    @Override
    public void emitirSom() {
        System.out.println(nome + " diz: Miau miau!");
    }
}
