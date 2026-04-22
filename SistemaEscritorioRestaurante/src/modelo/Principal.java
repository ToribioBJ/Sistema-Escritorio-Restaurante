package modelo;

import vista.IncioSecion;

public class Principal {

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> {
            new IncioSecion().setVisible(true);
        });
    }
}
