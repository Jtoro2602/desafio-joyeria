package modelo.vo;

import java.sql.Timestamp;

public class VentaVO {

    private int id;
    private int clienteId;
    private int joyaId;
    private int cantidad;
    private double precioUnitario;
    private double total;
    private Timestamp fecha;

    public VentaVO() {
    }

    public VentaVO(int id, int clienteId, int joyaId, int cantidad, double precioUnitario, double total, Timestamp fecha) {
        this.id = id;
        this.clienteId = clienteId;
        this.joyaId = joyaId;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
        this.total = total;
        this.fecha = fecha;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getClienteId() {
        return clienteId;
    }

    public void setClienteId(int clienteId) {
        this.clienteId = clienteId;
    }

    public int getJoyaId() {
        return joyaId;
    }

    public void setJoyaId(int joyaId) {
        this.joyaId = joyaId;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public double getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(double precioUnitario) {
        this.precioUnitario = precioUnitario;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public Timestamp getFecha() {
        return fecha;
    }

    public void setFecha(Timestamp fecha) {
        this.fecha = fecha;
    }
}
