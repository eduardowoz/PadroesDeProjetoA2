package Questao4;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Deque;
import java.util.ArrayDeque;

public class ContextoValidacao {
    
    private final DocumentoNFe documento;
    private final List<String> erros = new ArrayList<>();
    private final Deque<Runnable> acoesRollback = new ArrayDeque<>();
    private int falhasConsecutivas = 0;
    private boolean circuitBreakerAtivado = false;
    private static final int LIMITE_FALHAS = 3;

    public ContextoValidacao(DocumentoNFe documento) {
        this.documento = documento;
    }

    public DocumentoNFe obterDocumento() { return documento; }
    public List<String> obterErros() { return Collections.unmodifiableList(erros); }
    public boolean obteveSucessoAteAgora() { return erros.isEmpty(); }
    
    public int obterFalhasConsecutivas() { return falhasConsecutivas; }
    public boolean isCircuitBreakerAtivado() { return circuitBreakerAtivado; }
    
    public void registrarFalha(String mensagem) {
        erros.add(mensagem);
        falhasConsecutivas++;
        if (falhasConsecutivas >= LIMITE_FALHAS) {
            circuitBreakerAtivado = true;
        }
    }
    
    public void registrarSucesso() {
        falhasConsecutivas = 0; 
    }

    public void registrarAcaoRollback(Runnable acao) {
        acoesRollback.push(acao);
    }
    
    public void executarRollback() {
        System.out.println("\n[ROLLBACK] Executando ações de desfazimento...");
        while (!acoesRollback.isEmpty()) {
            acoesRollback.pop().run();
        }
    }
}
