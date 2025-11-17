package Questao1;

public class ContextoFinanceiro {
    
    private final double valorCarteira;
    private final double volatilidade;
    private final double nivelConfianca;
    private final int horizonteTempoDias;
    
    public ContextoFinanceiro(double valorCarteira, double volatilidade, double nivelConfianca, int horizonteTempoDias) {
        this.valorCarteira = valorCarteira;
        this.volatilidade = volatilidade;
        this.nivelConfianca = nivelConfianca;
        this.horizonteTempoDias = horizonteTempoDias;
    }
    
    public double obterValorCarteira() { return valorCarteira; }
    public double obterVolatilidade() { return volatilidade; }
    public double obterNivelConfianca() { return nivelConfianca; }
    public int obterHorizonteTempoDias() { return horizonteTempoDias; }
}
