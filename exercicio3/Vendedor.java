/**
 * Classe Vendedor - Subclasse de Funcionario
 * Vendedores recebem um bônus de 10% sobre o salário + comissão sobre vendas
 */
public class Vendedor extends Funcionario {
    private double totalVendas;
    private double taxaComissao;
    
    public Vendedor(String nome, double salario, double totalVendas, double taxaComissao) {
        super(nome, salario);
        this.totalVendas = totalVendas;
        this.taxaComissao = taxaComissao;
    }
    
    public double getTotalVendas() {
        return totalVendas;
    }
    
    public void setTotalVendas(double totalVendas) {
        this.totalVendas = totalVendas;
    }
    
    public double getTaxaComissao() {
        return taxaComissao;
    }
    
    public void setTaxaComissao(double taxaComissao) {
        this.taxaComissao = taxaComissao;
    }
    
    @Override
    public double calcularBonus() {
        // Vendedor recebe 10% do salário + comissão sobre vendas
        double bonusFixo = salario * 0.10;
        double comissao = totalVendas * taxaComissao;
        return bonusFixo + comissao;
    }
    
    @Override
    public void exibirInformacoes() {
        System.out.println("Cargo: Vendedor");
        System.out.println("Total de Vendas: R$ " + String.format("%.2f", totalVendas));
        System.out.println("Taxa de Comissão: " + (taxaComissao * 100) + "%");
        super.exibirInformacoes();
    }
}
