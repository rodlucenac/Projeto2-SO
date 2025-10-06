import java.util.*;

public class Barbearia {
    private final int nBarbeiros;
    private final int mCadeirasEspera;
    private final Queue<Cliente> fila;
    private int barbeirosOcupados = 0;

    public Barbearia(int nBarbeiros, int mCadeirasEspera) {
        this.nBarbeiros = nBarbeiros;
        this.mCadeirasEspera = mCadeirasEspera;
        this.fila = new LinkedList<>();
    }

    public boolean cortaCabelo(Cliente c) throws InterruptedException {
        synchronized (this) {
            if (barbeirosOcupados == nBarbeiros && fila.size() >= mCadeirasEspera) {
                System.out.printf("Cliente %d tentou entrar na barbearia, mas está lotada... indo dar uma voltinha%n",
                        c.getID());
                return false;
            }

            fila.add(c);
            System.out.printf("Cliente %d esperando corte...%n", c.getID());

            this.notifyAll();
        }

        synchronized (c.lock) {
            while (!c.foiChamado) {
                c.lock.wait();
            }
        }

        synchronized (c.lock) {
            while (!c.corteConcluido) {
                c.lock.wait();
            }
        }

        synchronized (this) {
            System.out.printf("Cliente %d terminou o corte... saindo da barbearia!%n", c.getID());
        }
        synchronized (c.lock) {
            c.saiu = true;
            c.lock.notifyAll();
        }

        return true;
    }

    public Cliente proximoCliente(Barbeiro b) throws InterruptedException {
        Cliente proximo;
        synchronized (this) {
            while (fila.isEmpty()) {
                System.out.printf("Barbeiro %d indo dormir um pouco... não há clientes na barbearia...%n", b.getID());
                this.wait();
                System.out.printf("Barbeiro %d acordou! Começando os trabalhos!%n", b.getID());
            }

            proximo = fila.remove();
            barbeirosOcupados++;

            synchronized (proximo.lock) {
                proximo.foiChamado = true;
                proximo.idBarbeiroAtendente = b.getID();
                proximo.lock.notifyAll();
            }
        }

        System.out.printf("Cliente %d cortando cabelo com Barbeiro %d%n", proximo.getID(), b.getID());
        return proximo;
    }

    public void corteTerminado(Barbeiro b, Cliente c) throws InterruptedException {
        synchronized (c.lock) {
            c.corteConcluido = true;
            c.lock.notifyAll();

            while (!c.saiu) {
                c.lock.wait();
            }
        }

        synchronized (this) {
            barbeirosOcupados--;
            this.notifyAll();
        }
    }
}
