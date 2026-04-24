/**
 * Classe abstrata Veiculo
 * Define características e comportamentos comuns a todos os veículos
 */
public abstract class Veiculo {
    protected String marca;
    protected String modelo;
    
    public Veiculo(String marca, String modelo) {
        this.marca = marca;
        this.modelo = modelo;
    }
    
    public String getMarca() {
        return marca;
    }
    
    public void setMarca(String marca) {
        this.marca = marca;
    }
    
    public String getModelo() {
        return modelo;
    }
    
    public void setModelo(String modelo) {
        this.modelo = modelo;
    }
    
    // Método concreto - implementado na classe abstrata
    public void exibirDados() {
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
    }
    
    // Método abstrato - deve ser implementado pelas subclasses
    public abstract void acelerar();
}
