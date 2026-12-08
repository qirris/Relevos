package ejercicio1;

import org.iesalandalus.programacion.utilidades.Entrada;

public class Principal {

    public static void main(String[] args) {
        Carrera carrera = new Carrera();
        Thread[] corredores = new Thread[Carrera.NUMERO_CORREDORES];

        // Se crea los 4 hilos y los ponemos a esperar a la salida
        for (int i = 0; i < corredores.length; i++) {
            corredores[i] = new Thread(new Corredor(i + 1, carrera));
        }

        for (Thread corredor : corredores) {
            corredor.start();
        }

        try {
            if (carrera.esperarPreparados()) {
                System.out.println("Todos los hilos creados.");
                System.out.println("Pulsa Enter para dar la salida.");
                Entrada.cadena();
                carrera.darSalida();
            }

            // Esperamos a que terminen los cuatro corredores
            for (Thread corredor : corredores) {
                corredor.join();
            }

            if (!carrera.estaCancelada()) {
                System.out.println("Todos los hilos terminaron.");
            }
        } catch (InterruptedException e) {
            carrera.cancelar();
            for (Thread corredor : corredores) {
                corredor.interrupt();
            }
            Thread.currentThread().interrupt();
            System.err.println("Se ha interrumpido la carrera.");
        }
    }
}