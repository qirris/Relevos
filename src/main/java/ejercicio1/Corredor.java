package ejercicio1;

public class Corredor implements Runnable {

    private final int numero;
    private final Carrera carrera;

    public Corredor(int numero, Carrera carrera) {
        this.numero = numero;
        this.carrera = carrera;
    }

    @Override
    public void run() {
        try {
            if (!carrera.esperarTurno(numero)) {
                return;
            }

            // Es para simular el tiempo que tarda el corredor en hacer su tramo
            System.out.println("Soy el hilo " + numero + ", corriendo...");
            Thread.sleep(500);

            if (numero < Carrera.NUMERO_CORREDORES) {
                System.out.println("Terminé. Paso el testigo al hilo " + (numero + 1));
                // Es para esperar dos segundos antes de dar el turno al siguiente corredor
                Thread.sleep(2000);
                carrera.pasarTestigo();
            } else {
                System.out.println("Terminé!");
            }
        } catch (InterruptedException e) {
            carrera.cancelar();
            Thread.currentThread().interrupt();
            System.err.println("Se ha interrumpido el corredor " + numero + ".");
        }
    }
}