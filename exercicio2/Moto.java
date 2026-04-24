/**
 * Classe Moto - Subclasse de Veiculo
 * Implementa o comportamento específico de uma moto
 */
public class Moto extends Veiculo {
    private int cilindradas;
    
    public Moto(String marca, String modelo, int cilindradas) {
        super(marca, modelo);
        this.cilindradas = cilindradas;
    }
    
    public int getCilindradas() {
        return cilindradas;
    }
    
    public void setCilindradas(int cilindradas) {
        this.cilindradas = cilindradas;
    }
    
    @Override
    public void acelerar() {
        System.out.println("A moto " + marca + " " + modelo + " de " + cilindradas + "cc está acelerando!");
        System.out.println("Vroooom! 🏍️");
    }
    
    @Override
    public void exibirDados() {
        super.exibirDados(); // Chama o método da classe pai
        System.out.println("Cilindradas: " + cilindradas + "cc");
        System.out.println("Tipo: Moto");
    }
}
