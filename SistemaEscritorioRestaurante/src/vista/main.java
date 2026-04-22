package vista;

import dao.DAOPlatoImpl;
import modelo.Plato;

public class main {

    public static void main(String[] args) {

        DAOPlatoImpl daoPlato = new DAOPlatoImpl();
        try {
            Plato plato = daoPlato.obtenerPlatoPorNombre("Chaufa c/Pollo"); // Cambia por un nombre que exista
            if (plato != null) {
                System.out.println("Plato encontrado: " + plato.getNombre() + " a " + plato.getPrecio());
            } else {
                System.out.println("El plato no fue encontrado.");
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
