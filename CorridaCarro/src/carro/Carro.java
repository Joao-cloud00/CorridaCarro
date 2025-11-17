package carro;
import java.util.Random;

public class Carro extends Thread {

    private static final double LINHA_CHEGADA_M = 200.0;

    private static final long DELTA_TEMPO_MS = 100; // 100ms

    private static final double DELTA_TEMPO_S = DELTA_TEMPO_MS / 1000.0; // 0.1s

    private static final double MAX_ACELERACAO = 15.0;

    private double posicaoAtual; // S (final)

    private double velocidadeAtual; // V (final)

    private final Random random;

    public Carro(String nome) {
        super(nome);
        this.posicaoAtual = 0.0; // S0 (Posição inicial)
        this.velocidadeAtual = 0.0; // V0 (Velocidade inicial)
        this.random = new Random();
    }

    private static synchronized void imprimirLog(String mensagem) {
        System.out.println(mensagem);
    }

    @Override
    public void run() {
        while (this.posicaoAtual < LINHA_CHEGADA_M) {
            // a = [0.0, 15.0)
            double aceleracao = random.nextDouble() * MAX_ACELERACAO;

            double V0 = this.velocidadeAtual;
            double S0 = this.posicaoAtual;

            // V = V0 + at
            this.velocidadeAtual = V0 + (aceleracao * DELTA_TEMPO_S);

            //S = S0 + Vt
            double deslocamentoNestaIteracao = this.velocidadeAtual * DELTA_TEMPO_S;
            this.posicaoAtual = S0 + deslocamentoNestaIteracao;

            String logMsg = String.format(
                "O %s andou %.0fm e já percorreu %.0fm",
                getName(),
                deslocamentoNestaIteracao,
                this.posicaoAtual
            );

            imprimirLog(logMsg);
            
            try {
                Thread.sleep(DELTA_TEMPO_MS);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.err.println("Thread " + getName() + " foi interrompida.");
            }
        }
        
        imprimirLog(
            "*** " + getName() + " alcançou a linha de chegada ***"
        );
    }
}