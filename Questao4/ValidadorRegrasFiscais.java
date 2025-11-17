package Questao4;

public class ValidadorRegrasFiscais extends ValidadorAbstrato {

    public ValidadorRegrasFiscais() {
        super("Validador Regras Fiscais", 3000, true);
    }

    @Override
    protected boolean logicaDeValidacao(ContextoValidacao contexto) throws Exception {
        DocumentoNFe doc = contexto.obterDocumento();
        
        double impostoEsperado = doc.obterValorTotal() * 0.18;
        double diferenca = Math.abs(impostoEsperado - doc.obterImpostosDeclarados());
        
        if (diferenca > 0.01) {
            System.out.println("  -> FALHA: Diferença no cálculo de impostos: " + diferenca);
            return false;
        }
        
        Thread.sleep(200);
        
        System.out.println("  -> SUCESSO: Regras fiscais validadas.");
        return true;
    }
}
