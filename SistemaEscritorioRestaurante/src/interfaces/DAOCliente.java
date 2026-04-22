package interfaces;

import java.util.List;
import modelo.Cliente;

public interface DAOCliente {

    public void registrar(Cliente cli) throws Exception;

    public void eliminar(Cliente cli) throws Exception;

    public List<Cliente> listar() throws Exception;
}
