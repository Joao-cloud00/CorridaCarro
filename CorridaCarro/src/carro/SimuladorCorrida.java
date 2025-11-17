package carro;

public class SimuladorCorrida {

    public static void main(String[] args) {

        final int NUMERO_DE_CARROS = 5;

        System.out.println(">>> PREPARAR... A CORRIDA VAI COMEÇAR! <<<");

        Carro[] carros = new Carro[NUMERO_DE_CARROS];

        for (int i = 0; i < NUMERO_DE_CARROS; i++) {
            String nomeCarro = String.format("Carro_%02d", i + 1);
            carros[i] = new Carro(nomeCarro);
        }
        for (Carro carro : carros) {
            carro.start();
        }
        for (Carro carro : carros) {
            try {
                carro.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.err.println("A thread 'main' foi interrompida.");
            }
        }

        System.out.println(">>> FIM DA CORRIDA! Todos os carros chegaram. <<<");
    }
}
