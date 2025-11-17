package Questao4;

public class ValidationChain {

    private final ValidadorAbstrato primeiroValidador;

    public ValidationChain() {
        ValidadorAbstrato v1 = new ValidadorSchemaXML();
        ValidadorAbstrato v2 = new ValidadorCertificadoDigital();
        ValidadorAbstrato v3 = new ValidadorRegrasFiscais();
        ValidadorAbstrato v4 = new ValidadorBancoDados();
        ValidadorAbstrato v5 = new ValidadorServicoSEFAZ();

        v1.setProximo(v2)
          .setProximo(v3)
          .setProximo(v4)
          .setProximo(v5);

        this.primeiroValidador = v1;
    }

    public void executar(DocumentoNFe documento) {
        
        System.out.println("\n>>> INICIANDO CADEIA DE VALIDAÇÃO: " + documento.obterNumero() + " <<<");
        
        ContextoValidacao contexto = new ContextoValidacao(documento);
        primeiroValidador.validar(contexto);

        if (!contexto.obteveSucessoAteAgora()) {
            System.out.println("\n--- VALIDAÇÃO FALHOU ---");
            contexto.executarRollback();
        } else {
            System.out.println("\n--- VALIDAÇÃO CONCLUÍDA COM SUCESSO ---");
        }
        
        System.out.println("\n*** RESUMO DO CONTEXTO ***");
        contexto.obterErros().forEach(System.out::println);
        System.out.println("Circuit Breaker Ativado: " + contexto.isCircuitBreakerAtivado());
        System.out.println("Status BD: " + (documento.estaInseridoNoBanco() ? "INSERIDO" : "REMOVIDO/NÃO INSERIDO"));
        System.out.println("Protocolo SEFAZ: " + documento.obterProtocoloSefaz());
    }
}
