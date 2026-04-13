package controlador;

import modelo.dao.ClienteDAO;
import modelo.dao.JoyaDAO;
import modelo.dao.VentaDAO;
import modelo.vo.ClienteVO;
import modelo.vo.JoyaVO;
import vista.PanelVentas;

import javax.swing.table.DefaultTableModel;
import java.util.List;

public class VentaControlador {

    private final PanelVentas vista;
    private final ClienteDAO clienteDAO;
    private final JoyaDAO joyaDAO;
    private final VentaDAO ventaDAO;
    private final DefaultTableModel modeloTablaVentas;

    private List<ClienteVO> listaClientes;
    private List<JoyaVO> listaJoyas;
    private List<ClienteVO> listaClientesFiltro;

    public VentaControlador(PanelVentas vista, ClienteDAO clienteDAO, JoyaDAO joyaDAO, VentaDAO ventaDAO) {
        this.vista = vista;
        this.clienteDAO = clienteDAO;
        this.joyaDAO = joyaDAO;
        this.ventaDAO = ventaDAO;

        this.modeloTablaVentas = new DefaultTableModel(
                new Object[]{"ID", "Cliente", "Joya", "Cantidad", "Precio Unitario", "Total", "Fecha"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        this.vista.setModeloTabla(modeloTablaVentas);

        cargarEventos();
        cargarClientes();
        cargarJoyas();
        cargarFiltroClientes();
        listarVentas();
    }

    public void listarVentas() {
        modeloTablaVentas.setRowCount(0);

        List<Object[]> lista = ventaDAO.listarVentas();
        for (Object[] fila : lista) {
            modeloTablaVentas.addRow(new Object[]{
                    fila[0],
                    fila[1],
                    fila[2],
                    fila[3],
                    String.format("$%,.0f", fila[4]),
                    String.format("$%,.0f", fila[5]),
                    fila[6]
            });
        }
    }

    private void cargarEventos() {
        vista.getBtnVender().addActionListener(e -> registrarVenta());
        vista.getBtnFiltrarCliente().addActionListener(e -> filtrarVentasPorCliente());
        vista.getBtnFiltrarFecha().addActionListener(e -> filtrarVentasPorFecha());
        vista.getBtnMostrarTodo().addActionListener(e -> mostrarTodo());
    }

    private void cargarClientes() {
        vista.getCmbCliente().removeAllItems();
        listaClientes = clienteDAO.listar();

        for (ClienteVO c : listaClientes) {
            vista.getCmbCliente().addItem(c.getNombre());
        }
    }

    private void cargarJoyas() {
        vista.getCmbJoya().removeAllItems();
        listaJoyas = joyaDAO.listar();

        for (JoyaVO j : listaJoyas) {
            vista.getCmbJoya().addItem(j.getNombre() + " - Stock: " + j.getStock());
        }
    }

    private void cargarFiltroClientes() {
        vista.getCmbFiltroCliente().removeAllItems();
        vista.getCmbFiltroCliente().addItem("Todos");

        listaClientesFiltro = clienteDAO.listar();
        for (ClienteVO c : listaClientesFiltro) {
            vista.getCmbFiltroCliente().addItem(c.getNombre());
        }
    }

    private boolean validarVenta() {
        if (vista.getCmbCliente().getSelectedIndex() == -1) {
            vista.mostrarMensaje("Seleccione un cliente");
            return false;
        }

        if (vista.getCmbJoya().getSelectedIndex() == -1) {
            vista.mostrarMensaje("Seleccione una joya");
            return false;
        }

        if (vista.getCantidad().isEmpty()) {
            vista.mostrarMensaje("Ingrese la cantidad");
            return false;
        }

        try {
            int cantidad = Integer.parseInt(vista.getCantidad());
            if (cantidad <= 0) {
                vista.mostrarMensaje("La cantidad debe ser mayor a 0");
                return false;
            }
        } catch (NumberFormatException e) {
            vista.mostrarMensaje("La cantidad debe ser numérica");
            return false;
        }

        return true;
    }

    private void registrarVenta() {
        if (!validarVenta()) {
            return;
        }

        int indexCliente = vista.getCmbCliente().getSelectedIndex();
        int indexJoya = vista.getCmbJoya().getSelectedIndex();

        if (indexCliente == -1 || indexJoya == -1) {
            vista.mostrarMensaje("Debe seleccionar cliente y joya");
            return;
        }

        ClienteVO cliente = listaClientes.get(indexCliente);
        JoyaVO joya = listaJoyas.get(indexJoya);

        int cantidad = Integer.parseInt(vista.getCantidad());

        boolean registrado = ventaDAO.registrarVenta(cliente.getId(), joya.getId(), cantidad);

        if (registrado) {
            vista.mostrarMensaje("Venta registrada correctamente");
            listarVentas();
            cargarJoyas();
            vista.limpiarVenta();
        } else {
            vista.mostrarMensaje("No se pudo registrar la venta (stock insuficiente)");
        }
    }

    private void filtrarVentasPorCliente() {
        String clienteSeleccionado = vista.getCmbFiltroCliente().getSelectedItem().toString();

        modeloTablaVentas.setRowCount(0);

        if (clienteSeleccionado.equals("Todos")) {
            listarVentas();
            return;
        }

        List<Object[]> lista = ventaDAO.listarVentasPorCliente(clienteSeleccionado);

        for (Object[] fila : lista) {
            modeloTablaVentas.addRow(new Object[]{
                    fila[0],
                    fila[1],
                    fila[2],
                    fila[3],
                    String.format("$%,.0f", fila[4]),
                    String.format("$%,.0f", fila[5]),
                    fila[6]
            });
        }
    }

    private void filtrarVentasPorFecha() {
        String fechaDesde = vista.getFechaDesde();
        String fechaHasta = vista.getFechaHasta();

        if (fechaDesde.isEmpty() || fechaHasta.isEmpty()) {
            vista.mostrarMensaje("Ingrese ambas fechas");
            return;
        }

        modeloTablaVentas.setRowCount(0);

        List<Object[]> lista = ventaDAO.listarVentasPorFecha(fechaDesde, fechaHasta);

        for (Object[] fila : lista) {
            modeloTablaVentas.addRow(new Object[]{
                    fila[0],
                    fila[1],
                    fila[2],
                    fila[3],
                    String.format("$%,.0f", fila[4]),
                    String.format("$%,.0f", fila[5]),
                    fila[6]
            });
        }
    }

    private void mostrarTodo() {
        vista.limpiarFiltros();
        listarVentas();
    }
}