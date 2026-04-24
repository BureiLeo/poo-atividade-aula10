/**
 * Classe principal para testar os veículos
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("    SISTEMA DE GERENCIAMENTO DE VEÍCULOS");
        System.out.println("========================================");
        System.out.println();
        
        // Instanciar objetos Carro
        Carro carro1 = new Carro("Toyota", "Corolla", 4);
        Carro carro2 = new Carro("Honda", "Civic", 4);
        
        // Instanciar objetos Moto
        Moto moto1 = new Moto("Yamaha", "MT-07", 689);
        Moto moto2 = new Moto("Honda", "CB 500", 471);
        
        // Testar Carro 1
        System.out.println("--- CARRO 1 ---");
        carro1.exibirDados();
        carro1.acelerar();
        System.out.println();
        
        // Testar Carro 2
        System.out.println("--- CARRO 2 ---");
        carro2.exibirDados();
        carro2.acelerar();
        System.out.println();
        
        // Testar Moto 1
        System.out.println("--- MOTO 1 ---");
        moto1.exibirDados();
        moto1.acelerar();
        System.out.println();
        
        // Testar Moto 2
        System.out.println("--- MOTO 2 ---");
        moto2.exibirDados();
        moto2.acelerar();
        System.out.println();
        
        // Demonstração de polimorfismo
        System.out.println("========================================");
        System.out.println("    DEMONSTRAÇÃO DE POLIMORFISMO");
        System.out.println("========================================");
        System.out.println();
        
        Veiculo[] veiculos = {carro1, carro2, moto1, moto2};
        
        for (Veiculo veiculo : veiculos) {
            veiculo.acelerar();
            System.out.println();
        }
    }
}
