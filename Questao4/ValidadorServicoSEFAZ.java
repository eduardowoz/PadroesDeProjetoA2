package Questao4;

public class ValidadorServicoSEFAZ extends ValidadorAbstrato {

    public ValidadorServicoSEFAZ() {
        super("Validador Serviço SEFAZ", 5000, true);
    }

    @Override
    protected boolean logicaDeValidacao(ContextoValidacao contexto) throws Exception {
        DocumentoNFe doc = contexto.obterDocumento();
        
        if (doc.obterNumero().endsWith("FALHA")) {
            System.out.println("  -> FALHA: SEFAZ rejeitou o documento.");
            return false;
        }
        
        Thread.sleep(4000); 
        
        doc.definirProtocoloSefaz("PROT-" + doc.obterNumero());
        System.out.println("  -> SUCESSO: Documento autorizado pela SEFAZ (simulado).");
        return true;
    }
}
