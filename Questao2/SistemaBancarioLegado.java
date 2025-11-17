package Questao2;

import java.util.HashMap;
import java.util.Random;

public class SistemaBancarioLegado {
    
    private final Random random = new Random();
    private static final String CAMPO_OBRIGATORIO = "id_estabelecimento";
    
    public RespostaLegada processarTransacao(HashMap<String, Object> parametros) {
        
        System.out.println("[LEGADO] Processando transacao...");
        
        if (!parametros.containsKey(CAMPO_OBRIGATORIO)) {
            System.out.println("[LEGADO] ERRO: Campo obrigatório " + CAMPO_OBRIGATORIO + " ausente.");
            return new RespostaLegada(99, null, "CAMPO OBRIGATÓRIO AUSENTE: " + CAMPO_OBRIGATORIO);
        }
        
        double valor = (double) parametros.getOrDefault("valor", 0.0);
        
        if (valor > 5000.0) {
            System.out.println("[LEGADO] Transacao recusada: valor alto.");
            return new RespostaLegada(40, null, "VALOR EXCEDE LIMITE DE CREDITO");
        }
        
        String ref = "LEG-" + (random.nextInt(9000) + 1000);
        
        System.out.println("[LEGADO] Transacao aprovada com sucesso. Código: " + ref);
        return new RespostaLegada(20, ref, "TRANSACAO APROVADA");
    }
}
