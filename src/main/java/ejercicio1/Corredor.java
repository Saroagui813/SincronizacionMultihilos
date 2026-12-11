package ejercicio1;

import java.util.concurrent.CountDownLatch;

public class Corredor implements Runnable {

    private final int numero;
    private final CountDownLatch testigo;
    private final CountDownLatch siguienteTestigo;

    public Corredor(int numero, CountDownLatch testigo, CountDownLatch siguienteTestigo) {
        this.numero = numero;
        this.testigo = testigo;
        this.siguienteTestigo = siguienteTestigo;
    }

    @Override
    public void run() {
        try {
            testigo.await();

            System.out.println("Soy el hilo " + numero + ", corriendo...");
            Thread.sleep(2000);

            if (siguienteTestigo != null) {
                System.out.println("Terminé. Paso el testigo al hilo " + (numero + 1));
                siguienteTestigo.countDown();
            } else {
                System.out.println("Terminé!");
            }
        } catch (InterruptedException e) {
            System.out.println("El hilo " + numero + " ha sido interrumpido.");
            Thread.currentThread().interrupt();
        }
    }
}