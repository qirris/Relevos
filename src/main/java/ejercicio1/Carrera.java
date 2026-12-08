package ejercicio1;

public class Carrera {

    public static final int NUMERO_CORREDORES = 4;

    private int preparados;
    private int turno;
    private boolean cancelada;

    public synchronized boolean esperarPreparados() throws InterruptedException {
        // Esperamos hasta que los cuatro corredores estén listos
        while (preparados < NUMERO_CORREDORES && !cancelada) {
            wait();
        }

        return !cancelada;
    }

    public synchronized boolean esperarTurno(int numero) throws InterruptedException {
        preparados++;
        if (preparados == NUMERO_CORREDORES) {
            notifyAll();
        }

        // Cada corredor espera hasta que su número sea el turno actual
        while (turno != numero && !cancelada) {
            wait();
        }

        return !cancelada;
    }

    public synchronized void darSalida() {
        if (!cancelada) {
            System.out.println("Doy la salida!!");
            turno = 1;
            notifyAll();
        }
    }

    public synchronized void pasarTestigo() {
        if (!cancelada) {
            turno++;
            notifyAll();
        }
    }

    public synchronized void cancelar() {
        cancelada = true;
        notifyAll();
    }

    public synchronized boolean estaCancelada() {
        return cancelada;
    }
}