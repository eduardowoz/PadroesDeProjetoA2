package Questao2;

public class Main {
    public static void main(String[] args) {
        
        SistemaBancarioLegado sistemaLegado = new SistemaBancarioLegado();
        
        ProcessadorTransacoes processador = new AdaptadorTransacoes(sistemaLegado);
        
        System.out.println(">>> TESTE DE INTEGRAÇÃO BANCÁRIA (ADAPTER PATTERN) <<<\n");
        
        System.out.println("--- TESTE 1: Aprovado em BRL (Valor: R$ 150.00) ---");
        RespostaTransacao r1 = processador.autorizar("1234-5678-9012-3456", 150.00, "BRL");
        System.out.println("[CLIENTE] Resposta Recebida: " + r1);
        
        System.out.println("\n");
        
        System.out.println("--- TESTE 2: Recusado em USD (Valor: R$ 8000.00) ---");
        RespostaTransacao r2 = processador.autorizar("9876-5432-1098-7654", 8000.00, "USD");
        System.out.println("[CLIENTE] Resposta Recebida: " + r2);
        
        System.out.println("\n");
        
        System.out.println("--- TESTE 3: Falha no campo obrigatório (Moeda: JPY -> 0) ---");
        RespostaTransacao r3 = processador.autorizar("1111-2222-3333-4444", 300.00, "JPY");
        System.out.println("[CLIENTE] Resposta Recebida: " + r3);
    }
}
