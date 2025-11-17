package Questao3;

public class EstadoDesligada implements EstadoUsina {

    @Override
    public void entrar(ControladorReator reator) {
        System.out.println("[DESLIGADA] Usina desligada com segurança. Condições estáveis.");
    }

    @Override
    public void verificarCondicoes(ControladorReator reator) {
        if (reator.obterDados().obterTemperatura() > 100) {
            System.out.println("[DESLIGADA] Temperatura subindo. Iniciando Operação Normal.");
            reator.definirEstado(new EstadoOperacaoNormal());
        }
    }

    @Override
    public void sair(ControladorReator reator) {
        System.out.println("[DESLIGADA] Iniciando procedimento de startup...");
    }

    @Override
    public String obterNomeEstado() { return "DESLIGADA"; }
}

