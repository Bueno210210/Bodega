package controllers;

import dao.FuncionarioDAO;
import java.sql.SQLException;
import java.util.ArrayList;
import model.Funcionario;

public class FuncionarioController {
    
    private FuncionarioDAO dao;
    
    public FuncionarioController()
    {
        dao = new FuncionarioDAO();
    }
    
    public void cadastrarFuncionario(Funcionario funcionario) throws SQLException
    {
        dao.salvar(funcionario);
    }
    
    public ArrayList<Funcionario> buscarFuncionario() throws SQLException
    {
        return dao.listar();
    }
}
