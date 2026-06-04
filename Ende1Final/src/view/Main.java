package view;

import controller.LoginController;

public class Main {

    public static void main(String[] args) {

        PantallaLogin login = new PantallaLogin();

        new LoginController(login);

        login.setVisible(true);
    }
}
