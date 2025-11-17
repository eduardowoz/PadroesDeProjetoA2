package Questao4;

public class DocumentoNFe {
    
    private final String numero;
    private final String xml;
    private final String certificadoDigital;
    private final double valorTotal;
    private final double impostosDeclarados;
    private boolean inseridoNoBanco;
    private String protocoloSefaz;

    public DocumentoNFe(String numero, String xml, String certificadoDigital, double valorTotal, double impostosDeclarados) {
        this.numero = numero;
        this.xml = xml;
        this.certificadoDigital = certificadoDigital;
        this.valorTotal = valorTotal;
        this.impostosDeclarados = impostosDeclarados;
        this.inseridoNoBanco = false;
        this.protocoloSefaz = null;
    }

    public String obterNumero() { return numero; }
    public String obterXml() { return xml; }
    public String obterCertificadoDigital() { return certificadoDigital; }
    public double obterValorTotal() { return valorTotal; }
    public double obterImpostosDeclarados() { return impostosDeclarados; }
    
    public boolean estaInseridoNoBanco() { return inseridoNoBanco; }
    public void definirInseridoNoBanco(boolean inserido) { this.inseridoNoBanco = inserido; }
    
    public String obterProtocoloSefaz() { return protocoloSefaz; }
    public void definirProtocoloSefaz(String protocolo) { this.protocoloSefaz = protocolo; }
}
