/**
 * Classe abstrata Animal
 * Define o contrato para todos os animais emitirem som
 */
public abstract class Animal {
    protected String nome;
    
    public Animal(String nome) {
        this.nome = nome;
    }
    
    public String getNome() {
        return nome;
    }
    
    public void setNome(String nome) {
        this.nome = nome;
    }
    
    // Método abstrato que deve ser implementado pelas subclasses
    public abstract void emitirSom();
}
