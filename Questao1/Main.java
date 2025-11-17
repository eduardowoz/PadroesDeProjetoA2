package Questao1;

public class Main {
    
    public static void main(String[] args) {
        
        ContextoFinanceiro contexto = new ContextoFinanceiro(
            20_000_000.00, 
            0.20,          
            0.98,        
            252       
        );

        SistemaAnaliseRisco sistema = new SistemaAnaliseRisco(contexto);
        
        System.out.println(">>> SISTEMA DE ANÁLISE DE RISCO FINANCEIRO (STRATEGY PATTERN) <<<");
        System.out.println("Parâmetros da Carteira: R$ " + contexto.obterValorCarteira());
        System.out.println("-----------------------------------------------------------------");

        sistema.definirEstrategia(new EstrategiaValorEmRisco());
        System.out.println(sistema.analisar());

        sistema.definirEstrategia(new EstrategiaExpectedShortfall());
        System.out.println(sistema.analisar());

        sistema.definirEstrategia(new EstrategiaStressTesting());
        System.out.println(sistema.analisar());
    }
}
