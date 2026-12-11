package ejercicio2;

import java.util.concurrent.Semaphore;

public class Caja {

    private final int numero;

    private final Semaphore semaforo = new Semaphore(1, true);

    public Caja(int numero) {
        this.numero = numero;
    }

    public int getNumero() {
        return numero;
    }

    public void entrar() throws InterruptedException {
        semaforo.acquire();
    }

    public void salir() {
        semaforo.release();
    }
}
