package controller;

import dao.UsuarioDAO;
import model.Usuario;
import view.PantallaClases;
import view.PantallaLogin;


import javax.swing.*;

public class LoginController {

    private PantallaLogin vista;
    private UsuarioDAO dao = new UsuarioDAO();

    public LoginController(PantallaLogin vista) {
        this.vista = vista;
        init();
    }

    private void init() {

        vista.getBtnLogin().addActionListener(e -> {

            String user = vista.getTxtUser().getText();
            String pass = new String(vista.getTxtPass().getPassword());

            Usuario u = dao.login(user, pass);

            if (u == null) {
                JOptionPane.showMessageDialog(null, "Login incorrecto");
                return;
            }

            vista.dispose();

            // =========================
            // Rolaren araberako bistaratzea
            // =========================
            if (u.getRol().equals("ADMIN")) {

                PantallaClases pc = new PantallaClases();
                new ClasesController(pc);

                pc.setVisible(true);
            }

        });
    }
}