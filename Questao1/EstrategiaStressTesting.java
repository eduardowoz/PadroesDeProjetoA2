package Questao1;

public class EstrategiaStressTesting implements EstrategiaRisco {

    @Override
    public String calcularRisco(ContextoFinanceiro contexto) {
        double fatorChoque = 0.35;
        double perdaStress = contexto.obterValorCarteira() * fatorChoque;
        
        return String.format("MÉTRICA: Stress Testing\n"
                           + "  Resultado Estimado: R$ %.2f\n"
                           + "  Detalhe: Perda sob choque de %.0f%% no mercado.", 
                           perdaStress, fatorChoque * 100);
    }
}
