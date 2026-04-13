package controlador;

import modelo.dao.ReporteDAO;
import vista.PanelReportes;

public class ReporteControlador {

    private final PanelReportes vista;
    private final ReporteDAO dao;

    public ReporteControlador(PanelReportes vista, ReporteDAO dao) {
        this.vista = vista;
        this.dao = dao;

        cargarEventos();
        cargarReportes();
    }

    public void cargarReportes() {
        try {
            double totalVentas = dao.obtenerTotalVentas();
            String joyaMasVendida = dao.obtenerJoyaMasVendida();
            String clienteTop = dao.obtenerClienteConMasCompras();

            vista.setTotalVentas(String.format("$%,.0f", totalVentas));
            vista.setJoyaMasVendida(joyaMasVendida);
            vista.setClienteTop(clienteTop);

        } catch (Exception e) {
            vista.mostrarMensaje("Error al cargar reportes: " + e.getMessage());
        }
    }

    private void cargarEventos() {
        vista.getBtnActualizarReporte().addActionListener(e -> cargarReportes());
    }
}