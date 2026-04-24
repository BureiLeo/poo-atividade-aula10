/**
 * Classe Gerente - Subclasse de Funcionario
 * Gerentes recebem um bônus de 20% sobre o salário
 */
public class Gerente extends Funcionario {
    private String departamento;
    
    public Gerente(String nome, double salario, String departamento) {
        super(nome, salario);
        this.departamento = departamento;
    }
    
    public String getDepartamento() {
        return departamento;
    }
    
    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }
    
    @Override
    public double calcularBonus() {
        // Gerente recebe 20% de bônus
        return salario * 0.20;
    }
    
    @Override
    public void exibirInformacoes() {
        System.out.println("Cargo: Gerente");
        System.out.println("Departamento: " + departamento);
        super.exibirInformacoes();
    }
}
