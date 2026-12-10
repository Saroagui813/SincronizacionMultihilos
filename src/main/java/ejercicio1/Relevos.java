package ejercicio1;

import java.util.concurrent.CountDownLatch;

public class Relevos {

    private static final int CORREDORES = 4;

    public static void main(String[] args) {
        // Un testigo por corredor: un CountDownLatch que necesita una sola señal
        CountDownLatch[] testigos = new CountDownLatch[CORREDORES];
        for (int i = 0; i < CORREDORES; i++) {
            testigos[i] = new CountDownLatch(1);
        }

        // Se crean e inician los hilos; todos quedan esperando su testigo
        Thread[] hilos = new Thread[CORREDORES];
        for (int i = 0; i < CORREDORES; i++) {
            CountDownLatch siguiente = (i < CORREDORES - 1) ? testigos[i + 1] : null;
            Corredor corredor = new Corredor(i + 1, testigos[i], siguiente);
            hilos[i] = new Thread(corredor, "Corredor " + (i + 1));
            hilos[i].start();
        }
        System.out.println("Todos los hilos creados.");

        System.out.println("Doy la salida!!");
        testigos[0].countDown();

        // El hilo principal espera a que terminen todos
        try {
            for (Thread hilo : hilos) {
                hilo.join();
            }
        } catch (InterruptedException e) {
            System.out.println("El hilo principal ha sido interrumpido.");
            Thread.currentThread().interrupt();
            return;
        }

        System.out.println("Todos los hilos terminaron.");
    }
}
