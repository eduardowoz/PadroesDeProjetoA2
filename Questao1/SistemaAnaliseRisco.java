package Questao1;

public class SistemaAnaliseRisco {
    
    private EstrategiaRisco estrategia;
    private final ContextoFinanceiro contexto;

    public SistemaAnaliseRisco(ContextoFinanceiro contexto) {
        this.contexto = contexto;
    }
    
    public void definirEstrategia(EstrategiaRisco novaEstrategia) {
        this.estrategia = novaEstrategia;
    }

    public String analisar() {
        if (estrategia == null) {
            return "ERRO: Nenhuma estratégia de risco definida.";
        }
        System.out.println("--- Executando " + this.estrategia.getClass().getSimpleName() + " ---");
        return estrategia.calcularRisco(contexto);
    }
}
