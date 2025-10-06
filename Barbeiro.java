import java.util.concurrent.ThreadLocalRandom;

public class Barbeiro extends Pessoa implements Runnable {
    private final Barbearia barbearia;

    public Barbeiro(int id, Barbearia barbearia) {
        super(id);
        this.barbearia = barbearia;
    }

    @Override
    public void run() {
        try {
            while (true) {
                Cliente c = barbearia.proximoCliente(this);

                int tempoCorte = ThreadLocalRandom.current().nextInt(1000, 3001);
                Thread.sleep(tempoCorte);

                barbearia.corteTerminado(this, c);

                int pausa = ThreadLocalRandom.current().nextInt(1000, 3001);
                Thread.sleep(pausa);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
