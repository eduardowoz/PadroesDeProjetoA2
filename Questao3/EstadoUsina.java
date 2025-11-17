package Questao3;

public interface EstadoUsina {
    
    void entrar(ControladorReator reator);
    void verificarCondicoes(ControladorReator reator);
    void sair(ControladorReator reator);
    String obterNomeEstado();
}