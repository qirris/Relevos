package ejercicio2;

public class SuperMarket {

    private final Caja[] cajas;
    private long resultados;

    public SuperMarket(int numeroCajas) {
        if (numeroCajas <= 0) {
            throw new IllegalArgumentException("El número de cajas debe ser positivo.");
        }

        cajas = new Caja[numeroCajas];
        for (int i = 0; i < cajas.length; i++) {
            cajas[i] = new Caja(i + 1);
        }
    }

    public int getNumeroCajas() {
        return cajas.length;
    }

    public Caja getCaja(int indice) {
        return cajas[indice];
    }

    public synchronized void registrarPago(int pago) {
        // Todas las cajas suman sus cobros al mismo total
        resultados += pago;
    }

    public synchronized long getResultados() {
        return resultados;
    }

    public static void main(String[] args) {
        if (args.length != 2) {
            System.err.println("Uso: SuperMarket <clientes> <cajas>");
            return;
        }

        int numeroClientes;
        int numeroCajas;

        try {
            // Leemos M y N de los argumentos del programa
            numeroClientes = Integer.parseInt(args[0]);
            numeroCajas = Integer.parseInt(args[1]);
        } catch (NumberFormatException e) {
            System.err.println("El número de clientes y de cajas debe ser entero.");
            return;
        }

        if (numeroClientes <= 0 || numeroCajas <= 0) {
            System.err.println("El número de clientes y de cajas debe ser mayor que cero.");
            return;
        }

        SuperMarket supermercado = new SuperMarket(numeroCajas);
        Thread[] clientes = new Thread[numeroClientes];

        // Creamos un hilo por cada cliente del supermercado
        for (int i = 0; i < clientes.length; i++) {
            clientes[i] = new Thread(new Cliente(i + 1, supermercado));
            clientes[i].start();
        }

        try {
            // Cerramos el supermercado cuando todos los clientes hayan terminado
            for (Thread cliente : clientes) {
                cliente.join();
            }
        } catch (InterruptedException e) {
            for (Thread cliente : clientes) {
                cliente.interrupt();
            }
            Thread.currentThread().interrupt();
            System.err.println("Se ha interrumpido la espera de los clientes.");
            return;
        }

        System.out.println("Supermercado cerrado.");
        System.out.println("Ganancias: " + supermercado.getResultados());
    }
}