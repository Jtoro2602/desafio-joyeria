package controlador;

import modelo.dao.JoyaDAO;
import modelo.vo.JoyaVO;
import vista.PanelJoyas;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

public class JoyaControlador {

    private PanelJoyas vista;
    private JoyaDAO dao;
    private DefaultTableModel modeloTabla;
    private int idSeleccionado = -1;

    public JoyaControlador(PanelJoyas vista, JoyaDAO dao) {
        this.vista = vista;
        this.dao = dao;

        configurarTabla();
        cargarEventos();
        listarJoyas();
    }

    private void configurarTabla() {
        modeloTabla = new DefaultTableModel();
        modeloTabla.addColumn("ID");
        modeloTabla.addColumn("Nombre");
        modeloTabla.addColumn("Material");
        modeloTabla.addColumn("Peso");
        modeloTabla.addColumn("Precio");
        modeloTabla.addColumn("Stock");

        vista.getTblJoyas().setModel(modeloTabla);
    }

    public void listarJoyas() {
        modeloTabla.setRowCount(0);

        List<JoyaVO> lista = dao.listar();
        for (JoyaVO j : lista) {
            modeloTabla.addRow(new Object[]{
                j.getId(),
                j.getNombre(),
                j.getMaterial(),
                j.getPeso(),
                String.format("$%,.0f", j.getPrecio()),
                j.getStock()
            });
        }
    }

    private void cargarEventos() {
        vista.getBtnAgregar().addActionListener(e -> agregarJoya());
        vista.getBtnActualizar().addActionListener(e -> actualizarJoya());
        vista.getBtnEliminar().addActionListener(e -> eliminarJoya());
        vista.getBtnLimpiar().addActionListener(e -> limpiarFormulario());

        vista.getTblJoyas().addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                seleccionarFila();
            }
        });
    }

    private boolean validarCampos() {
        if (vista.getNombre().isEmpty()) {
            vista.mostrarMensaje("Ingrese el nombre");
            return false;
        }

        if (vista.getMaterial().isEmpty()) {
            vista.mostrarMensaje("Ingrese el material");
            return false;
        }

        if (vista.getPeso().isEmpty() || vista.getPrecio().isEmpty() || vista.getStock().isEmpty()) {
            vista.mostrarMensaje("Complete peso, precio y stock");
            return false;
        }

        try {
            double peso = Double.parseDouble(vista.getPeso());
            double precio = Double.parseDouble(vista.getPrecio());
            int stock = Integer.parseInt(vista.getStock());

            if (peso <= 0 || precio <= 0 || stock < 0) {
                vista.mostrarMensaje("Peso y precio deben ser mayores a 0, stock no puede ser negativo");
                return false;
            }
        } catch (NumberFormatException e) {
            vista.mostrarMensaje("Peso, precio y stock deben ser numéricos");
            return false;
        }

        return true;
    }

    private void agregarJoya() {
        if (!validarCampos()) return;

        JoyaVO joya = new JoyaVO();
        joya.setNombre(vista.getNombre());
        joya.setMaterial(vista.getMaterial());
        joya.setPeso(Double.parseDouble(vista.getPeso()));
        joya.setPrecio(Double.parseDouble(vista.getPrecio()));
        joya.setStock(Integer.parseInt(vista.getStock()));

        if (dao.insertar(joya)) {
            vista.mostrarMensaje("Joya agregada correctamente");
            listarJoyas();
            limpiarFormulario();
        } else {
            vista.mostrarMensaje("Error al agregar joya");
        }
    }

    private void actualizarJoya() {
        if (idSeleccionado == -1) {
            vista.mostrarMensaje("Seleccione una joya de la tabla");
            return;
        }

        if (!validarCampos()) return;

        JoyaVO joya = new JoyaVO();
        joya.setId(idSeleccionado);
        joya.setNombre(vista.getNombre());
        joya.setMaterial(vista.getMaterial());
        joya.setPeso(Double.parseDouble(vista.getPeso()));
        joya.setPrecio(Double.parseDouble(vista.getPrecio()));
        joya.setStock(Integer.parseInt(vista.getStock()));

        if (dao.actualizar(joya)) {
            vista.mostrarMensaje("Joya actualizada correctamente");
            listarJoyas();
            limpiarFormulario();
        } else {
            vista.mostrarMensaje("Error al actualizar joya");
        }
    }

    private void eliminarJoya() {
        if (idSeleccionado == -1) {
            vista.mostrarMensaje("Seleccione una joya de la tabla");
            return;
        }

        int confirmar = JOptionPane.showConfirmDialog(
                vista,
                "¿Desea eliminar la joya seleccionada?",
                "Confirmar",
                JOptionPane.YES_NO_OPTION
        );

        if (confirmar == JOptionPane.YES_OPTION) {
            if (dao.eliminar(idSeleccionado)) {
                vista.mostrarMensaje("Joya eliminada correctamente");
                listarJoyas();
                limpiarFormulario();
            } else {
                vista.mostrarMensaje("Error al eliminar joya");
            }
        }
    }

    private void seleccionarFila() {
        int fila = vista.getTblJoyas().getSelectedRow();

        if (fila != -1) {
            idSeleccionado = Integer.parseInt(vista.getTblJoyas().getValueAt(fila, 0).toString());
            vista.setNombre(vista.getTblJoyas().getValueAt(fila, 1).toString());
            vista.setMaterial(vista.getTblJoyas().getValueAt(fila, 2).toString());
            vista.setPeso(vista.getTblJoyas().getValueAt(fila, 3).toString());
            vista.setPrecio(vista.getTblJoyas().getValueAt(fila, 4).toString().replace("$", "").replace(",", ""));
            vista.setStock(vista.getTblJoyas().getValueAt(fila, 5).toString());
        }
    }

    private void limpiarFormulario() {
        vista.limpiarCampos();
        vista.getTblJoyas().clearSelection();
        idSeleccionado = -1;
    }
}