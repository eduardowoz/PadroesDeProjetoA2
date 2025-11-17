package Questao4;

public class Main {
    public static void main(String[] args) {
        
        ValidationChain pipeline = new ValidationChain();

        DocumentoNFe doc1 = new DocumentoNFe(
            "NF1000", 
            "<xml>conteudo</xml>",
            "CERT_OK",
            1000.00,
            180.00 
        );
        pipeline.executar(doc1);


        DocumentoNFe doc2 = new DocumentoNFe(
            "NF1001_FALHA", 
            "<xml>conteudo</xml>",
            "CERT_OK",
            1000.00,
            180.00
        );
        pipeline.executar(doc2);
        
        
        DocumentoNFe doc3 = new DocumentoNFe(
            "NF1002_CB",
            "", 
            "EXPIRADO", 
            100.00,
            10.00 
        );
        
        System.out.println("\n\n>>> PREPARANDO CENÁRIO CRÍTICO PARA CIRCUIT BREAKER <<<");
        pipeline.executar(doc3);
    }
}
