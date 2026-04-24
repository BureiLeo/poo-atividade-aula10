/**
 * Classe Carro - Subclasse de Veiculo
 * Implementa o comportamento específico de um carro
 */
public class Carro extends Veiculo {
    private int numeroPortas;
    
    public Carro(String marca, String modelo, int numeroPortas) {
        super(marca, modelo);
        this.numeroPortas = numeroPortas;
    }
    
    public int getNumeroPortas() {
        return numeroPortas;
    }
    
    public void setNumeroPortas(int numeroPortas) {
        this.numeroPortas = numeroPortas;
    }
    
    @Override
    public void acelerar() {
        System.out.println("O carro " + marca + " " + modelo + " está acelerando com suas " + numeroPortas + " portas!");
        System.out.println("Vruuuum! 🚗");
    }
    
    @Override
    public void exibirDados() {
        super.exibirDados(); // Chama o método da classe pai
        System.out.println("Número de Portas: " + numeroPortas);
        System.out.println("Tipo: Carro");
    }
}
