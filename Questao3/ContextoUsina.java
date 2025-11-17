package Questao3;

import java.time.LocalDateTime;

public class ContextoUsina {
    
    private double temperatura;
    private double pressao;
    private double nivelRadiacao;
    private boolean sistemaResfriamentoAtivo;
    
    private LocalDateTime inicioAlertaAmarelo;

    public ContextoUsina() {
        this.temperatura = 25.0;
        this.pressao = 1.0;
        this.nivelRadiacao = 0.1;
        this.sistemaResfriamentoAtivo = true;
    }

    public double obterTemperatura() { return temperatura; }
    public void definirTemperatura(double t) { this.temperatura = t; }
    
    public double obterPressao() { return pressao; }
    public void definirPressao(double p) { this.pressao = p; }
    
    public double obterNivelRadiacao() { return nivelRadiacao; }
    public void definirNivelRadiacao(double n) { this.nivelRadiacao = n; }
    
    public boolean sistemaResfriamentoOk() { return sistemaResfriamentoAtivo; }
    public void definirSistemaResfriamentoAtivo(boolean ativo) { this.sistemaResfriamentoAtivo = ativo; }
    
    public LocalDateTime obterInicioAlertaAmarelo() { return inicioAlertaAmarelo; }
    public void definirInicioAlertaAmarelo(LocalDateTime inicio) { this.inicioAlertaAmarelo = inicio; }
}
