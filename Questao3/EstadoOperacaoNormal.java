package Questao3;

public class EstadoOperacaoNormal implements EstadoUsina {

    @Override
    public void entrar(ControladorReator reator) {
        System.out.println("[OPERAÇÃO NORMAL] Reator operando dentro dos limites seguros.");
    }

    @Override
    public void verificarCondicoes(ControladorReator reator) {
        double temp = reator.obterDados().obterTemperatura();
        System.out.printf("[OPERAÇÃO NORMAL] Monitorando. Temp: %.1f°C | Resfriamento: %s\n", 
            temp, reator.obterDados().sistemaResfriamentoOk() ? "OK" : "FALHA");

        if (temp > 300) {
            System.out.println("ATENÇÃO: Temperatura acima de 300°C!");
            reator.obterDados().definirInicioAlertaAmarelo(java.time.LocalDateTime.now());
            reator.definirEstado(new EstadoAlertaAmarelo());
        }
    }

    @Override
    public void sair(ControladorReator reator) {
        System.out.println("[OPERAÇÃO NORMAL] Saindo do estado normal...");
    }

    @Override
    public String obterNomeEstado() { return "OPERACAO_NORMAL"; }
}
