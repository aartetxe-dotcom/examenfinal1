package view;

import javax.swing.*;
import java.awt.*;

public class PantallaClases extends JFrame {

    private JTable tabla;
    private JButton btnCrear, btnEditar, btnEliminar, btnSalir;

    // FORMULARIO
    private JPanel panelForm;
    private JTextField txtNombre, txtInstructor, txtHorario;
    private JButton btnGuardar, btnCancelar;
   

    public PantallaClases() {

        setTitle("Gestión de Clases");
        setSize(800, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        getContentPane().setLayout(new BorderLayout());

        // ================= TABLA =================
        tabla = new JTable();
        getContentPane().add(new JScrollPane(tabla), BorderLayout.CENTER);

        // ================= BOTONES =================
        JPanel panelBotones = new JPanel();

        btnCrear = new JButton("Crear Clases");
        btnEditar = new JButton("Editar Clases");
        btnEliminar = new JButton("Eliminar Clases");
        btnSalir = new JButton("Salir");

        panelBotones.add(btnCrear);
        panelBotones.add(btnEditar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnSalir);

        getContentPane().add(panelBotones, BorderLayout.NORTH);

        // ================= FORMULARIO =================
        panelForm = new JPanel(new GridLayout(4, 2));
        panelForm.setVisible(false);

        txtNombre = new JTextField();
        txtInstructor = new JTextField();
        txtHorario = new JTextField();

        btnGuardar = new JButton("Guardar");
        btnCancelar = new JButton("Cancelar");

        panelForm.add(new JLabel("Nombre"));
        panelForm.add(txtNombre);

        panelForm.add(new JLabel("Instructor"));
        panelForm.add(txtInstructor);

        panelForm.add(new JLabel("Horario"));
        panelForm.add(txtHorario);

        panelForm.add(btnGuardar);
        panelForm.add(btnCancelar);

        getContentPane().add(panelForm, BorderLayout.SOUTH);
    }

    // GETTERS
    public JTable getTabla() { return tabla; }

    public JButton getBtnCrear() { return btnCrear; }
    public JButton getBtnEditar() { return btnEditar; }
    public JButton getBtnEliminar() {return btnEliminar;}
    public JButton getBtnSalir() { return btnSalir; }

    public JPanel getPanelForm() { return panelForm; }

    public JTextField getTxtNombre() { return txtNombre; }
    public JTextField getTxtInstructor() { return txtInstructor; }
    public JTextField getTxtHorario() { return txtHorario; }

    public JButton getBtnGuardar() { return btnGuardar; }
    public JButton getBtnCancelar() { return btnCancelar; }
}