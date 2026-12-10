package ejercicio2;

import java.util.Objects;
import java.util.Random;
import java.util.concurrent.CountDownLatch;

public class Cliente implements Runnable {

    private final int numero;
    private final Caja[] cajas;
    private final SuperMarket supermercado;
    private final CountDownLatch cierre;
    private final Random aleatorio = new Random();

    public Cliente(int numero, Caja[] cajas, SuperMarket supermercado, CountDownLatch cierre) {
        Objects.requireNonNull(cajas, "ERROR: Las cajas no pueden ser nulas.");
        Objects.requireNonNull(supermercado, "ERROR: El supermercado no puede ser nulo.");
        Objects.requireNonNull(cierre, "ERROR: El contador de cierre no puede ser nulo.");

        this.numero = numero;
        this.cajas = cajas;
        this.supermercado = supermercado;
        this.cierre = cierre;
    }

    @Override
    public void run() {
        try {
            // 1. Compra durante un tiempo aleatorio (entre 0,5 y 3 segundos)
            Thread.sleep(500 + aleatorio.nextInt(2500));

            // 2. Elige una caja al azar y se pone en su cola
            Caja caja = cajas[aleatorio.nextInt(cajas.length)];
            System.out.println("Cliente " + numero + " se pone en la cola de la caja " + caja.getNumero());
            caja.entrar();

            // 3. Paga; el finally libera la caja aunque haya una interrupción
            try {
                Thread.sleep(1000);
                int importe = 1 + aleatorio.nextInt(100);
                supermercado.ingresar(importe);
                System.out.println("Cliente " + numero + " paga " + importe + " euros en la caja " + caja.getNumero());
            } finally {
                caja.salir();
            }
        } catch (InterruptedException e) {
            System.out.println("El cliente " + numero + " ha sido interrumpido.");
            Thread.currentThread().interrupt();
        } finally {
            // 4. Avisa de que este cliente ya ha terminado
            cierre.countDown();
        }
    }
}
