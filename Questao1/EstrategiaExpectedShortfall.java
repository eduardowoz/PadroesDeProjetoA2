package Questao1;

public class EstrategiaExpectedShortfall implements EstrategiaRisco {

    @Override
    public String calcularRisco(ContextoFinanceiro contexto) {
        double es = contexto.obterValorCarteira() 
                  * contexto.obterVolatilidade() 
                  * (1 - contexto.obterNivelConfianca())
                  * 1.7; 

        return String.format("MÉTRICA: Expected Shortfall (ES)\n"
                           + "  Resultado Estimado: R$ %.2f\n"
                           + "  Detalhe: Perda média em cenários extremos (além do VaR).", 
                           es);
    }
}
