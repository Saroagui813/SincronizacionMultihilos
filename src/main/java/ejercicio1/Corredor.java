package ejercicio1;

import java.util.Objects;
import java.util.Random;
import java.util.concurrent.CountDownLatch;

public class Corredor implements Runnable {

    private final int numero;
    private final CountDownLatch miTestigo;
    private final CountDownLatch testigoSiguiente; // null si es el último corredor

    public Corredor(int numero, CountDownLatch miTestigo, CountDownLatch testigoSiguiente) {
        Objects.requireNonNull(miTestigo, "ERROR: El testigo no puede ser nulo.");

        this.numero = numero;
        this.miTestigo = miTestigo;
        this.testigoSiguiente = testigoSiguiente;
    }

    @Override
    public void run() {
        try {
            // Espera hasta que su contador llegue a 0
            miTestigo.await();

            System.out.println("Soy el hilo " + numero + ", corriendo...");
            Thread.sleep(1000 + new Random().nextInt(1001)); // corre entre 1 y 2 segundos

            if (testigoSiguiente != null) {
                System.out.println("Terminé. Paso el testigo al hilo " + (numero + 1));
                Thread.sleep(2000);
                testigoSiguiente.countDown(); // despierta al siguiente corredor
            } else {
                System.out.println("Terminé!");
            }
        } catch (InterruptedException e) {
            System.out.println("El hilo " + numero + " ha sido interrumpido.");
            Thread.currentThread().interrupt();
        }
    }
}
