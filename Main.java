public class Main {
    public static void main(String[] args) {
        if (args.length != 3) {
            System.out.println("Uso: java Main <nBarbeiros> <mCadeirasEspera> <totalClientes>");
            return;
        }

        int n = Integer.parseInt(args[0]);
        int m = Integer.parseInt(args[1]);
        int totalClientes = Integer.parseInt(args[2]);

        Barbearia barbearia = new Barbearia(n, m);

        for (int i = 1; i <= n; i++) {
            Thread t = new Thread(new Barbeiro(i, barbearia), "Barbeiro-" + i);
            t.start();
        }

        for (int i = 1; i <= totalClientes; i++) {
            Thread t = new Thread(new Cliente(i, barbearia), "Cliente-" + i);
            t.start();
        }

        int tempoExecucao = 30000;

        try {
            Thread.sleep(tempoExecucao);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("\n⏹ Tempo limite atingido. Encerrando a simulação...");
        System.exit(0);
    }
}
