package Questao4;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public abstract class ValidadorAbstrato {
    
    protected ValidadorAbstrato proximoValidador;
    private final String nome;
    private final long timeoutMs;
    private final boolean requerSucessoAnterior;

    public ValidadorAbstrato(String nome, long timeoutMs, boolean requerSucessoAnterior) {
        this.nome = nome;
        this.timeoutMs = timeoutMs;
        this.requerSucessoAnterior = requerSucessoAnterior;
    }
    
    public ValidadorAbstrato setProximo(ValidadorAbstrato proximo) {
        this.proximoValidador = proximo;
        return proximo;
    }
    
    public void validar(ContextoValidacao contexto) {
        
        System.out.println("\n[VALIDAÇÃO] Iniciando: " + nome);

        if (contexto.isCircuitBreakerAtivado()) {
            System.out.println("  -> Pulado: Circuit Breaker ativado.");
            return;
        }

        if (requerSucessoAnterior && !contexto.obteveSucessoAteAgora()) {
            System.out.println("  -> Pulado: Requer sucesso nas validações anteriores.");
            chamarProximo(contexto);
            return;
        }
        
        boolean sucesso = executarComTimeout(contexto);
        
        if (!sucesso) {
            contexto.registrarFalha("Falha em " + nome);
        } else {
            contexto.registrarSucesso();
        }

        if (!contexto.isCircuitBreakerAtivado()) {
            chamarProximo(contexto);
        }
    }

    private void chamarProximo(ContextoValidacao contexto) {
        if (proximoValidador != null) {
            proximoValidador.validar(contexto);
        }
    }

    private boolean executarComTimeout(ContextoValidacao contexto) {
        ExecutorService executor = Executors.newSingleThreadExecutor();
        
        Callable<Boolean> tarefa = () -> {
            return logicaDeValidacao(contexto);
        };
        
        Future<Boolean> future = executor.submit(tarefa);
        
        try {
            boolean resultado = future.get(timeoutMs, TimeUnit.MILLISECONDS);
            executor.shutdown();
            return resultado;
        } catch (TimeoutException e) {
            future.cancel(true);
            System.out.println("  -> FALHA: Timeout de " + timeoutMs + "ms excedido.");
            executor.shutdownNow();
            return false;
        } catch (Exception e) {
            future.cancel(true);
            System.out.println("  -> FALHA: Erro na execução: " + e.getMessage());
            executor.shutdownNow();
            return false;
        }
    }

    protected abstract boolean logicaDeValidacao(ContextoValidacao contexto) throws Exception;
}
