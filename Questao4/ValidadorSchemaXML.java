package Questao4;

public class ValidadorSchemaXML extends ValidadorAbstrato {

    public ValidadorSchemaXML() {
        super("Validador Schema XML", 2000, false);
    }

    @Override
    protected boolean logicaDeValidacao(ContextoValidacao contexto) throws Exception {
        String xml = contexto.obterDocumento().obterXml();
        
        if (xml == null || xml.isEmpty()) {
            System.out.println("  -> FALHA: Conteúdo XML vazio.");
            return false;
        }
        
        Thread.sleep(100); 
        
        System.out.println("  -> SUCESSO: Estrutura XML validada (simulado).");
        return true;
    }
}
