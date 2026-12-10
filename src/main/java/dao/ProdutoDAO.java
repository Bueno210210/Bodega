package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import model.Alimento;
import model.Bebida;
import model.Produto;

public class ProdutoDAO {
    
    public void salvar(Produto produto) throws SQLException {
        
        try (Connection conn = DbConnection.getConexao()) {
            
            if (produto instanceof Alimento == true) {
                Alimento alimento = (Alimento) produto;
                
                String sql = "INSERT INTO produto "
                        + "(descricao, preco, marca, validade, tamanho, unidadeMedida, tipoAlimento) "
                        + "VALUES (?,?,?,?,?,?,?)";
                
                try (PreparedStatement query = conn.prepareStatement(sql)) {
                    query.setString(1, alimento.getDescricao());
                    query.setDouble(2, alimento.getPreco());
                    query.setString(3, alimento.getMarca());
                    query.setString(4, alimento.getValidade().toString());
                    query.setShort(5, alimento.getTamanho());
                    query.setString(6, alimento.getUnidadeMedida().toString());
                    query.setString(7, alimento.getTipoAlimento().toString());
                    
                    query.executeUpdate();
                }
                
            } else if (produto instanceof Bebida == true) {
                Bebida bebida = (Bebida) produto;
                
                String sql = "INSERT INTO produto "
                        + "(descricao, preco, marca, validade, tamanho, unidadeMedida, sabor, alcoolico, tipoBebida) "
                        + "VALUES (?,?,?,?,?,?,?,?,?)";
                
                try (PreparedStatement query = conn.prepareStatement(sql)) {
                    query.setString(1, bebida.getDescricao());
                    query.setDouble(2, bebida.getPreco());
                    query.setString(3, bebida.getMarca());
                    query.setString(4, bebida.getValidade().toString());
                    query.setShort(5, bebida.getTamanho());
                    query.setString(6, bebida.getUnidadeMedida().toString());
                    query.setString(7, bebida.getSabor());
                    query.setBoolean(8, bebida.isAlcoolico());
                    query.setString(9, bebida.getTipoBebida().toString());
                    
                    query.executeUpdate();
                }
                
            } else {
                String sql = "INSERT INTO produto "
                        + "(descricao, preco, marca, validade, tamanho, unidadeMedida) "
                        + "VALUES (?,?,?,?,?,?)";
                
                try (PreparedStatement query = conn.prepareStatement(sql)) {
                    query.setString(1, produto.getDescricao());
                    query.setDouble(2, produto.getPreco());
                    query.setString(3, produto.getMarca());
                    query.setString(4, produto.getValidade().toString());
                    query.setShort(5, produto.getTamanho());
                    query.setString(6, produto.getUnidadeMedida().toString());
                    
                    query.executeUpdate();
                }
            }
        }
    }
}
