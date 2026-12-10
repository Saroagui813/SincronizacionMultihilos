package ejercicio2;

import java.util.concurrent.CountDownLatch;

public class SuperMarket {

    private int resultados = 0; // recaudación total

    // synchronized porque varias cajas pueden cobrar a la vez
    public synchronized void ingresar(int importe) {
        resultados += importe;
    }

    public synchronized int getResultados() {
        return resultados;
    }

    public static void main(String[] args) {
        // Argumentos: M (clientes) y N (cajas)
        int m = 0;
        int n = 0;
        if (args.length == 2) {
            try {
                m = Integer.parseInt(args[0]);
                n = Integer.parseInt(args[1]);
            } catch (NumberFormatException e) {
                System.out.println("ERROR: Los argumentos deben ser números enteros.");
            }
        }
        if (m <= 0 || n <= 0) {
            System.out.println("Uso: java ejercicio2.SuperMarket <clientes M> <cajas N> (ambos mayores que 0)");
            return;
        }

        SuperMarket supermercado = new SuperMarket();

        Caja[] cajas = new Caja[n];
        for (int i = 0; i < n; i++) {
            cajas[i] = new Caja(i + 1);
        }

        // Cuenta atrás con una señal por cada cliente
        CountDownLatch cierre = new CountDownLatch(m);

        // Un hilo por cada cliente
        for (int i = 0; i < m; i++) {
            Cliente cliente = new Cliente(i + 1, cajas, supermercado, cierre);
            new Thread(cliente, "Cliente " + (i + 1)).start();
        }

        // El supermercado cierra cuando el contador llega a 0
        try {
            cierre.await();
        } catch (InterruptedException e) {
            System.out.println("El hilo principal ha sido interrumpido.");
            Thread.currentThread().interrupt();
            return;
        }

        System.out.println("Supermercado cerrado.");
        System.out.println("Ganancias: " + supermercado.getResultados());
    }
}
