package ejercicio1;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Relevos {

    private static final int CORREDORES = 4;

    public static void main(String[] args) {
        ExecutorService pool = Executors.newFixedThreadPool(CORREDORES);
        
        CountDownLatch siguienteTestigo = null;
        for (int i = CORREDORES; i >= 1; i--) {
            CountDownLatch testigo = new CountDownLatch(1);
            pool.execute(new Corredor(i, testigo, siguienteTestigo));
            siguienteTestigo = testigo;
        }
        CountDownLatch salida = siguienteTestigo;
        pool.shutdown();
        System.out.println("Todos los hilos creados.");

        try {
            Thread.sleep(1000);
            System.out.println("Doy la salida!!");
            salida.countDown();
            pool.awaitTermination(1, TimeUnit.MINUTES);
        } catch (InterruptedException e) {
            System.out.println("El hilo principal ha sido interrumpido.");
            Thread.currentThread().interrupt();
        }

        System.out.println("Todos los hilos terminaron.");
    }
}