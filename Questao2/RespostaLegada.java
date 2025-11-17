package Questao2;

public class RespostaLegada {
    
    private final int statusCodigo;
    private final String codigoReferencia;
    private final String descricaoStatus;

    public RespostaLegada(int statusCodigo, String codigoReferencia, String descricaoStatus) {
        this.statusCodigo = statusCodigo;
        this.codigoReferencia = codigoReferencia;
        this.descricaoStatus = descricaoStatus;
    }

    public int obterStatusCodigo() { return statusCodigo; }
    public String obterCodigoReferencia() { return codigoReferencia; }
    public String obterDescricaoStatus() { return descricaoStatus; }
}
