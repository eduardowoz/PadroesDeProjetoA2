package Questao4;

public class ValidadorCertificadoDigital extends ValidadorAbstrato {

    public ValidadorCertificadoDigital() {
        super("Validador Certificado Digital", 1500, false);
    }

    @Override
    protected boolean logicaDeValidacao(ContextoValidacao contexto) throws Exception {
        String certificado = contexto.obterDocumento().obterCertificadoDigital();
        
        if (certificado.equals("EXPIRADO")) {
            System.out.println("  -> FALHA: Certificado expirado ou revogado.");
            return false;
        }
        
        Thread.sleep(50);
        
        System.out.println("  -> SUCESSO: Certificado em conformidade (simulado).");
        return true;
    }
}
