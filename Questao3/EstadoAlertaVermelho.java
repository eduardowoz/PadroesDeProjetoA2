package Questao3;

public class EstadoAlertaVermelho implements EstadoUsina {

    @Override
    public void entrar(ControladorReator reator) {
        System.out.println("ALERTA VERMELHO ATIVADO. Risco de EMERGÊNCIA!");
    }

    @Override
    public void verificarCondicoes(ControladorReator reator) {
        ContextoUsina dados = reator.obterDados();
        
        if (!dados.sistemaResfriamentoOk()) {
            System.out.println("FALHA NO SISTEMA DE RESFRIAMENTO!");
            reator.definirEstado(new EstadoEmergencia());
            return;
        }

        if (dados.obterTemperatura() <= 400) {
            System.out.println("Temperatura reduzida. Voltando para alerta amarelo.");
            reator.definirEstado(new EstadoAlertaAmarelo());
        }
    }

    @Override
    public void sair(ControladorReator reator) {
        System.out.println("Saindo do alerta vermelho...");
    }

    @Override
    public String obterNomeEstado() { return "ALERTA_VERMELHO"; }
}
