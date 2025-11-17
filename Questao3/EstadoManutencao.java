package Questao3;

public class EstadoManutencao implements EstadoUsina {

    private final ControladorReator reator;

    public EstadoManutencao(ControladorReator reator) {
        this.reator = reator;
    }

    @Override
    public void entrar(ControladorReator reator) {
        System.out.println("MODO MANUTENÇÃO ATIVADO. Verificações automáticas suspensas.");
    }

    @Override
    public void verificarCondicoes(ControladorReator reator) {
        System.out.println("[MANUTENÇÃO] Intervenção humana em andamento. O sistema ignora alertas.");
    }

    @Override
    public void sair(ControladorReator reator) {
        System.out.println("Saindo do modo manutenção. Restaurando controle automático.");
    }

    @Override
    public String obterNomeEstado() { return "MANUTENCAO"; }
}
