package interfaces;

import java.util.List;
import modelo.Pedido;

public interface DAOPedido {

    
    public void registrar(Pedido ped) throws Exception;

    public void eliminar(Pedido ped) throws Exception;

    public List<Pedido> listar() throws Exception;

}