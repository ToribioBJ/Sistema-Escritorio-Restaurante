package interfaces;

import java.util.List;
import modelo.Empleado;

public interface DAOEmpleado {

    public void registrar(Empleado emp) throws Exception;

    public void eliminar(Empleado emp) throws Exception;

    public List<Empleado> listar() throws Exception;

}
