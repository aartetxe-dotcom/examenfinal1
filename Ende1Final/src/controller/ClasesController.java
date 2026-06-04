package controller;

import dao.ClasesDAO;
import model.Clases;
import view.PantallaClases;

import javax.swing.table.DefaultTableModel;
import java.util.ArrayList;

public class ClasesController {

    private PantallaClases vista;
    private ClasesDAO dao;

    private boolean modoEditar = false;
    private int idSeleccionado = -1;

    public ClasesController(PantallaClases vista) {

        this.vista = vista;
        this.dao = new ClasesDAO();

        cargarTabla();
        initEventos();
    }

    // =========================
    // TABLA
    // =========================
    private void cargarTabla() {

        DefaultTableModel modelo = new DefaultTableModel(
                new Object[]{"ID", "Nombre", "Instructor", "Horario"}, 0
        );

        ArrayList<Clases> lista = dao.obtenerClases();

        for (Clases c : lista) {
            modelo.addRow(new Object[]{
                    c.getIdClase(),
                    c.getNombre(),
                    c.getInstructor(),
                    c.getHorario()
            });
        }

        vista.getTabla().setModel(modelo);
    }

    // =========================
    // EVENTOS
    // =========================
    private void initEventos() {

        // CREAR
        vista.getBtnCrear().addActionListener(e -> {
            mostrarFormulario(false);
        });

        // EDITAR
        vista.getBtnEditar().addActionListener(e -> {

            int fila = vista.getTabla().getSelectedRow();

            if (fila == -1) return;

            idSeleccionado = (int) vista.getTabla().getValueAt(fila, 0);

            vista.getTxtNombre().setText(vista.getTabla().getValueAt(fila, 1).toString());
            vista.getTxtInstructor().setText(vista.getTabla().getValueAt(fila, 2).toString());
            vista.getTxtHorario().setText(vista.getTabla().getValueAt(fila, 3).toString());

            mostrarFormulario(true);
        });
        
	     // ELIMINAR
	        vista.getBtnEliminar().addActionListener(e -> {
	
	            int fila = vista.getTabla().getSelectedRow();
	
	            if (fila == -1) {
	                return;
	            }
	
	            int idClase = (int) vista.getTabla().getValueAt(fila, 0);
	
	            int opcion = javax.swing.JOptionPane.showConfirmDialog(
	                    vista,
	                    "¿Deseas eliminar la clase seleccionada?",
	                    "Confirmar eliminación",
	                    javax.swing.JOptionPane.YES_NO_OPTION
	            );
	
	            if (opcion == javax.swing.JOptionPane.YES_OPTION) {
	                dao.eliminarClase(idClase);
	                cargarTabla();
	            }
	        });

        
        // SALIR
        vista.getBtnSalir().addActionListener(e -> {
            vista.dispose(); // cierra la ventana
        });

        // GUARDAR (CREAR O EDITAR)
        vista.getBtnGuardar().addActionListener(e -> {

            Clases c = new Clases();
            c.setNombre(vista.getTxtNombre().getText());
            c.setInstructor(vista.getTxtInstructor().getText());
            c.setHorario(vista.getTxtHorario().getText());

            if (modoEditar) {
                c.setIdClase(idSeleccionado);
                dao.actualizarClase(c);
            } else {
                dao.insertarClase(c);
            }

            ocultarFormulario();
            cargarTabla();
        });

        // CANCELAR
        vista.getBtnCancelar().addActionListener(e -> {
            ocultarFormulario();
        });
    }

    // =========================
    // FORMULARIO
    // =========================
    private void mostrarFormulario(boolean editar) {

        modoEditar = editar;

        vista.getPanelForm().setVisible(true);
    }

    private void ocultarFormulario() {

        vista.getPanelForm().setVisible(false);

        vista.getTxtNombre().setText("");
        vista.getTxtInstructor().setText("");
        vista.getTxtHorario().setText("");

        idSeleccionado = -1;
        modoEditar = false;
    }
}