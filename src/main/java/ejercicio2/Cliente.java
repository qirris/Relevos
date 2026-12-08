package ejercicio2;

import java.util.Random;

public class Cliente implements Runnable {

    private final int numero;
    private final SuperMarket supermercado;

    public Cliente(int numero, SuperMarket supermercado) {
        this.numero = numero;
        this.supermercado = supermercado;
    }

    public int getNumero() {
        return numero;
    }

    @Override
    public void run() {
        Random aleatorio = new Random();

        try {
            // Simulamos un tiempo de compra distinto para cada cliente
            int tiempoCompra = 300 + aleatorio.nextInt(501);
            System.out.println("Cliente " + numero + " está comprando.");
            Thread.sleep(tiempoCompra);

            // Elegimos una caja y un importe de pago al azar
            int indiceCaja = aleatorio.nextInt(supermercado.getNumeroCajas());
            Caja caja = supermercado.getCaja(indiceCaja);
            int pago = 1 + aleatorio.nextInt(50);

            caja.atender(this, pago, supermercado);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("Se ha interrumpido el cliente " + numero + ".");
        }
    }
}