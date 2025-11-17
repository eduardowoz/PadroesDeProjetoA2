package Questao3;

import java.time.Duration;
import java.time.LocalDateTime;

public class ControladorReator {

    private EstadoUsina estadoAtual;
    private final ContextoUsina dados;
    private EstadoUsina estadoSuspenso; 
    private boolean passouPorAlertaVermelho = false;

    public ControladorReator() {
        this.dados = new ContextoUsina();
        this.estadoAtual = new EstadoDesligada();
        this.estadoAtual.entrar(this);
    }

    public void definirEstado(EstadoUsina novoEstado) {
        
        if (this.estadoAtual instanceof EstadoEmergencia && !(novoEstado instanceof EstadoDesligada)) {
            System.out.println("BLOQUEADO: Não é possível sair do estado de EMERGÊNCIA (exceto para Desligada).");
            return;
        }

        if (novoEstado instanceof EstadoEmergencia && !passouPorAlertaVermelho) {
            System.out.println("BLOQUEADO: EMERGÊNCIA só pode ser ativada após passar por ALERTA_VERMELHO.");
            return;
        }

        if (estadoAtual != null) {
            estadoAtual.sair(this);
        }

        System.out.println(">>> TRANSIÇÃO: " + estadoAtual.obterNomeEstado() + " -> " + novoEstado.obterNomeEstado());
        this.estadoAtual = novoEstado;

        this.estadoAtual.entrar(this);

        if (this.estadoAtual instanceof EstadoAlertaVermelho) {
            passouPorAlertaVermelho = true;
        }
    }

    public void verificar() {
        if (this.estadoAtual instanceof EstadoManutencao) {
            System.out.println("[MANUTENÇÃO] Verificações automáticas suspensas. Estado anterior: " + estadoSuspenso.obterNomeEstado());
            return;
        }
        estadoAtual.verificarCondicoes(this);
    }

    public void entrarModoManutencao() {
        if (!(estadoAtual instanceof EstadoManutencao)) {
            estadoSuspenso = estadoAtual; 
            definirEstado(new EstadoManutencao(this));
        }
    }

    public void sairModoManutencao() {
        if (estadoAtual instanceof EstadoManutencao && estadoSuspenso != null) {
            definirEstado(estadoSuspenso);
            estadoSuspenso = null; 
        }
    }

    public ContextoUsina obterDados() { return dados; }
    public EstadoUsina obterEstadoAtual() { return estadoAtual; }

    public void definirTemperatura(double t) { 
        this.dados.definirTemperatura(t);
        if (t <= 300) {
            this.dados.definirInicioAlertaAmarelo(null);
        }
    }
    public void falharResfriamento() { this.dados.definirSistemaResfriamentoAtivo(false); }
    public void repararResfriamento() { this.dados.definirSistemaResfriamentoAtivo(true); }

    public void simularPassagemTempo(Duration duracao) {
        if (dados.obterInicioAlertaAmarelo() != null) {
            LocalDateTime novoTempo = dados.obterInicioAlertaAmarelo().minus(duracao).plus(Duration.ofSeconds(31));
            dados.definirInicioAlertaAmarelo(novoTempo);
            System.out.println("[SIMULAÇÃO] Tempo em alerta avançado.");
        }
    }
}
