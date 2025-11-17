package Questao3;

import java.time.Duration;
import java.time.LocalDateTime;

public class EstadoAlertaAmarelo implements EstadoUsina {

    @Override
    public void entrar(ControladorReator reator) {
        System.out.println("ALERTA AMARELO ATIVADO. Aumentar resfriamento!");
    }

    @Override
    public void verificarCondicoes(ControladorReator reator) {
        ContextoUsina dados = reator.obterDados();
        double temp = dados.obterTemperatura();
        
        System.out.printf("[ALERTA AMARELO] Temp: %.1f°C. Tempo em alerta: %s\n", 
            temp, dados.obterInicioAlertaAmarelo() != null ? "Monitorando" : "Estável");

        if (temp > 400) {
            LocalDateTime inicio = dados.obterInicioAlertaAmarelo();
            if (inicio != null) {
                Duration duracao = Duration.between(inicio, LocalDateTime.now());
                long segundos = duracao.getSeconds();
                
                if (segundos >= 30) {
                    System.out.println("CRÍTICO: Temperatura > 400°C por mais de 30 segundos!");
                    reator.definirEstado(new EstadoAlertaVermelho());
                    return;
                }
            }
        }
        
        if (temp <= 300) {
            System.out.println("✓ Temperatura normalizada. Retornando à operação normal.");
            dados.definirInicioAlertaAmarelo(null); 
            reator.definirEstado(new EstadoOperacaoNormal());
        }
    }

    @Override
    public void sair(ControladorReator reator) {
        System.out.println("⚠️ Saindo do alerta amarelo...");
    }

    @Override
    public String obterNomeEstado() { return "ALERTA_AMARELO"; }
}
