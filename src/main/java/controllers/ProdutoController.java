package controllers;

import dao.ProdutoDAO;
import java.sql.SQLException;
import model.Produto;

public class ProdutoController {
    
    private ProdutoDAO dao;
    
    public ProdutoController()
    {
        dao = new ProdutoDAO();
    }
    
    public void cadastrarProduto(Produto produto) throws SQLException
    {
        dao.salvar(produto);
    }
}