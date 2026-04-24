import java.util.ArrayList;
import java.util.List;

/**
 * Classe principal para testar o sistema de funcionários
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("   SISTEMA DE GESTÃO DE FUNCIONÁRIOS");
        System.out.println("========================================");
        System.out.println();
        
        // Criar lista de funcionários
        List<Funcionario> funcionarios = new ArrayList<>();
        
        // Adicionar gerentes
        funcionarios.add(new Gerente("Carlos Silva", 8000.00, "Vendas"));
        funcionarios.add(new Gerente("Ana Paula", 9500.00, "TI"));
        funcionarios.add(new Gerente("Roberto Santos", 7500.00, "Financeiro"));
        
        // Adicionar vendedores
        funcionarios.add(new Vendedor("João Oliveira", 3000.00, 50000.00, 0.05));
        funcionarios.add(new Vendedor("Maria Costa", 3200.00, 75000.00, 0.05));
        funcionarios.add(new Vendedor("Pedro Alves", 2800.00, 40000.00, 0.04));
        
        // Exibir informações de todos os funcionários
        for (int i = 0; i < funcionarios.size(); i++) {
            System.out.println("--- FUNCIONÁRIO " + (i + 1) + " ---");
            funcionarios.get(i).exibirInformacoes();
            System.out.println();
        }
        
        // Calcular e exibir resumo dos bônus
        System.out.println("========================================");
        System.out.println("         RESUMO DE BÔNUS");
        System.out.println("========================================");
        System.out.println();
        
        double totalBonus = 0;
        double totalSalarios = 0;
        
        for (Funcionario func : funcionarios) {
            double bonus = func.calcularBonus();
            totalBonus += bonus;
            totalSalarios += func.getSalario();
            
            System.out.printf("%-20s | Bônus: R$ %10.2f%n", func.getNome(), bonus);
        }
        
        System.out.println();
        System.out.println("========================================");
        System.out.printf("Total em Salários:    R$ %10.2f%n", totalSalarios);
        System.out.printf("Total em Bônus:       R$ %10.2f%n", totalBonus);
        System.out.printf("Total Geral:          R$ %10.2f%n", totalSalarios + totalBonus);
        System.out.println("========================================");
        System.out.println();
        System.out.println("Total de funcionários: " + funcionarios.size());
    }
}
