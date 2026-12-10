package ejercicio2;

import java.util.concurrent.Semaphore;

public class Caja {

    private final int numero;

    // 1 permiso: un cliente cada vez. true = justo, se atiende por orden de llegada
    private final Semaphore semaforo = new Semaphore(1, true);

    public Caja(int numero) {
        this.numero = numero;
    }

    public int getNumero() {
        return numero;
    }

    // El cliente espera en la cola hasta que la caja está libre
    public void entrar() throws InterruptedException {
        semaforo.acquire();
    }

    // El cliente deja la caja libre para el siguiente
    public void salir() {
        semaforo.release();
    }
}
