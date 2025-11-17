package Questao2;

import java.util.HashMap;

public class AdaptadorTransacoes implements ProcessadorTransacoes {

    private final SistemaBancarioLegado legado;
    private static final String ID_ESTABELECIMENTO_PADRAO = "EST-00123";

    public AdaptadorTransacoes(SistemaBancarioLegado legado) {
        this.legado = legado;
    }

    @Override
    public RespostaTransacao autorizar(String cartao, double valor, String moeda) {
        System.out.println("\n[ADAPTER] Convertendo requisicao moderna...");
        
        HashMap<String, Object> parametrosLegado = converterRequisicao(cartao, valor, moeda);

        RespostaLegada respostaLegada = legado.processarTransacao(parametrosLegado);

        return converterResposta(respostaLegada);
    }

    private HashMap<String, Object> converterRequisicao(String cartao, double valor, String moeda) {
        HashMap<String, Object> parametros = new HashMap<>();
        
        parametros.put("cartao", cartao);
        parametros.put("valor", valor);
        
        parametros.put("codigo_moeda", converterMoedaParaCodigo(moeda));
        
        parametros.put("id_estabelecimento", ID_ESTABELECIMENTO_PADRAO);
        
        System.out.println("  -> Moeda " + moeda + " convertida para codigo " + parametros.get("codigo_moeda"));
        System.out.println("  -> Campo obrigatório 'id_estabelecimento' adicionado: " + ID_ESTABELECIMENTO_PADRAO);
        
        return parametros;
    }
    
    private RespostaTransacao converterResposta(RespostaLegada respostaLegada) {
        System.out.println("[ADAPTER] Convertendo resposta legado...");

        boolean sucesso = respostaLegada.obterStatusCodigo() == 20;

        String codigo = respostaLegada.obterCodigoReferencia() != null ? respostaLegada.obterCodigoReferencia() : "N/A";
        String mensagem = respostaLegada.obterDescricaoStatus();
        
        return new RespostaTransacao(sucesso, codigo, mensagem);
    }

    private int converterMoedaParaCodigo(String moeda) {
        return switch (moeda.toUpperCase()) {
            case "USD" -> 1;
            case "EUR" -> 2;
            case "BRL" -> 3;
            default -> 0; 
        };
    }
}
