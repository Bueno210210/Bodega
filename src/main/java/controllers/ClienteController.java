package controllers;

import dao.ClienteDAO;
import java.sql.SQLException;
import java.util.ArrayList;
import model.Cliente;

public class ClienteController {
    
    private ClienteDAO dao;

    public ClienteController() {
        
        dao = new ClienteDAO();
    }
    
    public void cadastrarCliente(Cliente cliente) throws SQLException
    {
        dao.salvar(cliente);
    }
    
    public ArrayList<Cliente> buscarClientes() throws SQLException
    {
       return dao.listar();
    }
     
    public void excluirCliente(int id) throws SQLException {
       dao.excluir(id);
    }
    
public void atualizarCliente(Cliente cliente) throws SQLException {
    dao.atualizar(cliente);
}

}
