package interfaces;

import java.util.List;
import modelo.Plato;

public interface DAOPlato {
 
    public void registrar(Plato pla) throws Exception;

    public void eliminar(Plato pla) throws Exception;

    public List<Plato> listar() throws Exception;

}
