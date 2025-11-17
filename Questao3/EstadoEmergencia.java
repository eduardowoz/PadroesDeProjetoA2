package Questao3;

public class EstadoEmergencia implements EstadoUsina {

    @Override
    public void entrar(ControladorReator reator) {
        System.out.println("EMERGÊNCIA ATIVADA! PROTOCOLO DE DESLIGAMENTO IMEDIATO!");
    }

    @Override
    public void verificarCondicoes(ControladorReator reator) {
        System.out.println("[EMERGÊNCIA] Operações automáticas suspensas. Aguardando intervenção e reparo.");
    }

    @Override
    public void sair(ControladorReator reator) {
        System.out.println("Saindo do estado de emergência (transição para Desligada).");
    }

    @Override
    public String obterNomeEstado() { return "EMERGENCIA"; }
}
