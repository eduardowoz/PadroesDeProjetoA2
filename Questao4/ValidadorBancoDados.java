package Questao4;

import java.util.Set;
import java.util.HashSet;

public class ValidadorBancoDados extends ValidadorAbstrato {

    private static final Set<String> NUMEROS_REGISTRADOS = new HashSet<>();

    public ValidadorBancoDados() {
        super("Validador Banco de Dados", 2500, false);
    }

    @Override
    protected boolean logicaDeValidacao(ContextoValidacao contexto) throws Exception {
        DocumentoNFe doc = contexto.obterDocumento();
        String numero = doc.obterNumero();
        
        if (NUMEROS_REGISTRADOS.contains(numero)) {
            System.out.println("  -> FALHA: NF-e duplicada no banco de dados.");
            return false;
        }

        doc.definirInseridoNoBanco(true);
        NUMEROS_REGISTRADOS.add(numero);
        System.out.println("  -> AÇÃO: Registro inserido temporariamente: " + numero);
        
        contexto.registrarAcaoRollback(() -> {
            System.out.println("  -> ROLLBACK: Removendo registro: " + numero);
            doc.definirInseridoNoBanco(false);
            NUMEROS_REGISTRADOS.remove(numero);
        });

        Thread.sleep(150);
        
        System.out.println("  -> SUCESSO: Verificação de duplicidade OK.");
        return true;
    }
}
