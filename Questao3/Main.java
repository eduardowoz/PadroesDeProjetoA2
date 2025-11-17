package Questao3;

import java.time.Duration;

public class Main {
    public static void main(String[] args) {
        
        ControladorReator reator = new ControladorReator();

        System.out.println("\n=== 1. INÍCIO E OPERAÇÃO NORMAL ===");
        reator.definirTemperatura(150);
        reator.verificar();

        System.out.println("\n=== 2. AQUECIMENTO PERIGOSO ===");
        reator.definirTemperatura(350);
        reator.verificar();
        
        System.out.println("\n=== 3. ALERTA CRÍTICO ===");
        reator.definirTemperatura(420);
        reator.verificar(); 

        System.out.println("... Simulando passagem de 31 segundos de temperatura alta ...");
        reator.simularPassagemTempo(Duration.ofSeconds(1)); 
        reator.verificar(); 
        
        System.out.println("\n=== 4. FALHA CATASTRÓFICA ===");
        reator.falharResfriamento(); 
        reator.verificar();

        System.out.println("\n=== 5. TESTE DE BLOQUEIO DE ESTADO ===");
        reator.repararResfriamento(); 
        reator.definirTemperatura(150); 
        reator.verificar(); 

        System.out.println("\n=== 6. TESTE DE MODO MANUTENÇÃO ===");
        ControladorReator reatorManutencao = new ControladorReator();
        reatorManutencao.definirTemperatura(180);
        reatorManutencao.verificar();
        
        reatorManutencao.entrarModoManutencao(); 
        
        reatorManutencao.definirTemperatura(450); 
        reatorManutencao.verificar(); 
        
        reatorManutencao.sairModoManutencao();
        reatorManutencao.verificar(); 
    } 
}
