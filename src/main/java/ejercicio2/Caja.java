package ejercicio2;

import java.util.ArrayList;
import java.util.List;

public class Caja {

    private final int numero;
    private final List<Cliente> cola = new ArrayList<>();

    public Caja(int numero) {
        this.numero = numero;
    }

    public void atender(Cliente cliente, int pago, SuperMarket supermercado)
            throws InterruptedException {
        esperarTurno(cliente);

        try {
            // El cliente sigue siendo el primero de la cola mientras se realiza el cobro
            System.out.printf("Caja %d atiende al cliente %d.%n", numero, cliente.getNumero());
            Thread.sleep(200);
            supermercado.registrarPago(pago);
            System.out.printf("Cliente %d paga %d euros en la caja %d.%n",
                    cliente.getNumero(), pago, numero);
        } finally {
            terminarTurno();
        }
    }

    private synchronized void esperarTurno(Cliente cliente) throws InterruptedException {
        cola.add(cliente);
        System.out.printf("Cliente %d se pone en la cola de la caja %d.%n",
                cliente.getNumero(), numero);

        try {
            // Dejamos avanzar únicamente al primer cliente de esta caja
            while (cola.get(0) != cliente) {
                wait();
            }
        } catch (InterruptedException e) {
            // Retiramos de la cola al cliente que ha dejado de esperar.
            for (int i = 0; i < cola.size(); i++) {
                if (cola.get(i) == cliente) {
                    cola.remove(i);
                    break;
                }
            }
            notifyAll();
            throw e;
        }
    }

    private synchronized void terminarTurno() {
        cola.remove(0);
        notifyAll();
    }
}