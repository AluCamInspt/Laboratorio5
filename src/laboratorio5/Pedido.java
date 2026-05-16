package laboratorio5;

import java.util.Date;

public class Pedido {

    private int idPedido;
    private Date fecha;
    private double total;
    private EstadoPedido estado;

    public void agregarDetalle(DetallePedido detalle) {

    }

    public double calcularTotal() {
        return 0;
    }

    public void confirmarPedido() {

    }

    public Pago generarPago() {
        return null;
    }

    public void cambiarEstado() {

    }
}