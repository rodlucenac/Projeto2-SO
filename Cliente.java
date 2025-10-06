import java.util.concurrent.ThreadLocalRandom;

public class Cliente extends Pessoa implements Runnable {
    final Object lock = new Object();
    volatile boolean foiChamado = false;
    volatile boolean corteConcluido = false;
    volatile boolean saiu = false;
    volatile int idBarbeiroAtendente = -1;

    private final Barbearia barbearia;

    public Cliente(int id, Barbearia barbearia) {
        super(id);
        this.barbearia = barbearia;
    }

    @Override
    public void run() {
        try {
            while (true) {
                foiChamado = false;
                corteConcluido = false;
                saiu = false;
                idBarbeiroAtendente = -1;

                boolean cortou = barbearia.cortaCabelo(this);

                int pausa = ThreadLocalRandom.current().nextInt(3000, 5001);
                Thread.sleep(pausa);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
