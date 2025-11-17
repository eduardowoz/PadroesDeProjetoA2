package Questao1;

public class EstrategiaValorEmRisco implements EstrategiaRisco {
    
    @Override
    public String calcularRisco(ContextoFinanceiro contexto) {
        double var = contexto.obterValorCarteira() 
                   * contexto.obterVolatilidade() 
                   * (1 - contexto.obterNivelConfianca());

        return String.format("MÉTRICA: Value at Risk (VaR)\n"
                           + "  Resultado Estimado: R$ %.2f\n"
                           + "  Detalhe: Perda máxima esperada com %.0f%% de confiança.", 
                           var, contexto.obterNivelConfianca() * 100);
    }
}
