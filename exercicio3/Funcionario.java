/**
 * Classe abstrata Funcionario
 * Define características e comportamentos comuns a todos os funcionários
 */
public abstract class Funcionario {
    protected String nome;
    protected double salario;
    
    public Funcionario(String nome, double salario) {
        this.nome = nome;
        this.salario = salario;
    }
    
    public String getNome() {
        return nome;
    }
    
    public void setNome(String nome) {
        this.nome = nome;
    }
    
    public double getSalario() {
        return salario;
    }
    
    public void setSalario(double salario) {
        this.salario = salario;
    }
    
    // Método abstrato - cada tipo de funcionário calcula seu bônus de forma diferente
    public abstract double calcularBonus();
    
    // Método concreto para exibir informações do funcionário
    public void exibirInformacoes() {
        System.out.println("Nome: " + nome);
        System.out.println("Salário: R$ " + String.format("%.2f", salario));
        System.out.println("Bônus: R$ " + String.format("%.2f", calcularBonus()));
        System.out.println("Salário Total: R$ " + String.format("%.2f", salario + calcularBonus()));
    }
}
