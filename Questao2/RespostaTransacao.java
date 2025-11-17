package Questao2;

public class RespostaTransacao {
    
    private final boolean sucesso;
    private final String codigoAutorizacao;
    private final String mensagem;

    public RespostaTransacao(boolean sucesso, String codigoAutorizacao, String mensagem) {
        this.sucesso = sucesso;
        this.codigoAutorizacao = codigoAutorizacao;
        this.mensagem = mensagem;
    }

    public boolean obterSucesso() { return sucesso; }
    public String obterCodigoAutorizacao() { return codigoAutorizacao; }
    public String obterMensagem() { return mensagem; }

    @Override
    public String toString() {
        return String.format("Status: %s | Código: %s | Mensagem: %s",
            sucesso ? "APROVADA" : "NEGADA", codigoAutorizacao, mensagem);
    }
}
