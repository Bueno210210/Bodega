package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.ArrayList;
import model.Cliente;
import model.Endereco;
import model.enums.EUf;

public class ClienteDAO {



    public void salvar(Cliente cliente) throws SQLException {
        String sql = "INSERT INTO cliente "
                + "(nome, cpf, data_nascimento, endereco_id)"
                + "VALUES (?,?,?,?)";

        String sqlEndereco = "INSERT INTO endereco "
                + "(cep, rua, numero, bairro, cidade, uf, complemento)"
                + "VALUES (?,?,?,?,?,?,?)";

        try (Connection conn = DbConnection.getConexao();
             PreparedStatement query = conn.prepareStatement(sql)) {

            query.setString(1, cliente.getNome());
            query.setString(2, cliente.getCpf());
            query.setString(3, cliente.getDataNascimento().toString());

            if (cliente.getEndereco() == null) {
                query.setNull(4, java.sql.Types.INTEGER);
            } else {
                try (PreparedStatement queryEndereco = conn.prepareStatement(sqlEndereco, Statement.RETURN_GENERATED_KEYS)) {
                    queryEndereco.setString(1, cliente.getEndereco().getCep());
                    queryEndereco.setString(2, cliente.getEndereco().getRua());
                    queryEndereco.setString(3, cliente.getEndereco().getNumero());
                    queryEndereco.setString(4, cliente.getEndereco().getBairro());
                    queryEndereco.setString(5, cliente.getEndereco().getCidade());
                    queryEndereco.setString(6, cliente.getEndereco().getUf().toString());
                    queryEndereco.setString(7, cliente.getEndereco().getComplemento());

                    int linhasAfetadas = queryEndereco.executeUpdate();

                    if (linhasAfetadas == 1) {
                        try (ResultSet resultado = queryEndereco.getGeneratedKeys()) {
                            if (resultado.next()) {
                                int idCriado = resultado.getInt(1);
                                query.setInt(4, idCriado);
                            }
                        }
                    }
                }
            }

            query.executeUpdate();
        }
    }

    public ArrayList<Cliente> listar() throws SQLException {
        ArrayList<Cliente> clientes = new ArrayList<>();

        String sql = "SELECT * FROM cliente";
        String cmdEndereco = "SELECT * FROM endereco WHERE id = ?";

        try (Connection conexao = DbConnection.getConexao();
             PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                int id = rs.getInt("id");
                int idEndereco = rs.getInt("endereco_id");
                String nome = rs.getString("nome");
                String cpf = rs.getString("cpf");
                LocalDate nascimento = LocalDate.parse(rs.getString("data_nascimento"));

                Cliente cliente = new Cliente(nome, cpf, nascimento, null);
                cliente.setId(id);

                if (idEndereco != 0) {
                    try (PreparedStatement stmtEndereco = conexao.prepareStatement(cmdEndereco)) {
                        stmtEndereco.setInt(1, idEndereco);

                        try (ResultSet rsEndereco = stmtEndereco.executeQuery()) {
                            while (rsEndereco.next()) {
                                String cep = rsEndereco.getString("cep");
                                String rua = rsEndereco.getString("rua");
                                String bairro = rsEndereco.getString("bairro");
                                String numero = rsEndereco.getString("numero");
                                String cidade = rsEndereco.getString("cidade");
                                String uf = rsEndereco.getString("uf");
                                String complemento = rsEndereco.getString("complemento");

                                EUf euf = EUf.valueOf(uf);

                                Endereco endereco = new Endereco(cep, rua, bairro, numero, cidade, euf, complemento);
                                cliente.setEndereco(endereco);
                            }
                        }
                    }
                }

                clientes.add(cliente);
            }
        }

        return clientes;
    }
    
    public void excluir(int id) throws SQLException {
        String sqlBuscaEndereco = "SELECT endereco_id FROM cliente WHERE id = ?";
        String sqlDeleteCliente = "DELETE FROM cliente WHERE id = ?";
        String sqlDeleteEndereco = "DELETE FROM endereco WHERE Endereco_id = ?";

        try (Connection conn = DbConnection.getConexao()) {
            int idEndereco = 0;

            try (PreparedStatement stmtBusca = conn.prepareStatement(sqlBuscaEndereco)) {
                stmtBusca.setInt(1, id);
                try (ResultSet rs = stmtBusca.executeQuery()) {
                    if (rs.next()) {
                        idEndereco = rs.getInt("endereco_id");
                    }
                }
            }

            try (PreparedStatement stmtCliente = conn.prepareStatement(sqlDeleteCliente)) {
                stmtCliente.setInt(1, id);
                stmtCliente.executeUpdate();
            }

            if (idEndereco > 0) {
                try (PreparedStatement stmtEndereco = conn.prepareStatement(sqlDeleteEndereco)) {
                    stmtEndereco.setInt(1, idEndereco);
                    stmtEndereco.executeUpdate();
                }
            }
        }
       }
    
    public void atualizar(Cliente cliente) throws SQLException {
        String cmd = "UPDATE cliente SET endereco_id = ?, nome = ?, cpf = ?, data_nascimento = ? "
                + "WHERE id = ?";

        Connection conexao = DbConnection.getConexao();
        PreparedStatement stmt = conexao.prepareStatement(cmd);

        stmt.setString(2, cliente.getNome());
        stmt.setString(3, cliente.getCpf());
        stmt.setString(4, cliente.getDataNascimento().toString());
        stmt.setInt(5, cliente.getId());

        String cmdEndereco = "SELECT endereco_id FROM cliente WHERE id = ?";
        PreparedStatement stmtEndereco = conexao.prepareStatement(cmdEndereco);
        stmtEndereco.setInt(1, cliente.getId());

        ResultSet rs = stmtEndereco.executeQuery();
        int idEndereco = 0;

        if (rs.next()) {
            idEndereco = rs.getInt("endereco_id");
        }

        // O cliente não tinha endereço
        if (idEndereco == 0) {
            if (cliente.getEndereco() != null) {
                String cmdCriarEndereco = "INSERT INTO endereco (cep, rua, numero, bairro, cidade, uf, complemento) "
                        + "VALUES (?,?,?,?,?,?,?)";

                PreparedStatement stmtCiarEndereco = conexao.prepareStatement(cmdCriarEndereco, Statement.RETURN_GENERATED_KEYS);
                stmtCiarEndereco.setString(1, cliente.getEndereco().getCep());
                stmtCiarEndereco.setString(2, cliente.getEndereco().getRua());
                stmtCiarEndereco.setString(3, cliente.getEndereco().getNumero());
                stmtCiarEndereco.setString(4, cliente.getEndereco().getBairro());
                stmtCiarEndereco.setString(5, cliente.getEndereco().getCidade());
                stmtCiarEndereco.setString(6, cliente.getEndereco().getUf().toString());
                stmtCiarEndereco.setString(7, cliente.getEndereco().getComplemento());

                int linhasAfetadas = stmtCiarEndereco.executeUpdate();

                if (linhasAfetadas == 1) {
                    try (ResultSet resultado = stmtCiarEndereco.getGeneratedKeys()) {
                        if (resultado.next()) {
                            int idCriado = resultado.getInt(1);
                            stmt.setInt(1, idCriado);
                            stmt.executeUpdate();
                        }
                    }
                }
            } else {
                stmt.setNull(1, java.sql.Types.INTEGER);
                stmt.executeUpdate();
            }
        } else if (cliente.getEndereco() != null) {
            // O cliente tinha endereço e agora vai atualizar
            String cmdAtualizarEndereco = "UPDATE endereco SET cep = ?, rua = ?, numero = ?, bairro = ?, cidade = ?, uf = ?, complemento = ? "
                    + "WHERE endereco_id = ?";

            PreparedStatement stmtAtualizarEndereco = conexao.prepareStatement(cmdAtualizarEndereco);
            stmtAtualizarEndereco.setString(1, cliente.getEndereco().getCep());
            stmtAtualizarEndereco.setString(2, cliente.getEndereco().getRua());
            stmtAtualizarEndereco.setString(3, cliente.getEndereco().getNumero());
            stmtAtualizarEndereco.setString(4, cliente.getEndereco().getBairro());
            stmtAtualizarEndereco.setString(5, cliente.getEndereco().getCidade());
            stmtAtualizarEndereco.setString(6, cliente.getEndereco().getUf().toString());
            stmtAtualizarEndereco.setString(7, cliente.getEndereco().getComplemento());
            stmtAtualizarEndereco.setInt(8, idEndereco);

            stmtAtualizarEndereco.executeUpdate();

            stmt.setInt(1, idEndereco);
            stmt.executeUpdate();
        } else {
            // Cliente tinha endereço e agora não tem mais
            stmt.setNull(1, java.sql.Types.INTEGER);
            stmt.executeUpdate();

            String cmdRemoveEndereco = "DELETE FROM endereco WHERE Endereco_id = ?";
            PreparedStatement stmtRemoveEndereco = conexao.prepareStatement(cmdRemoveEndereco);

            stmtRemoveEndereco.setInt(1, idEndereco);
            stmtRemoveEndereco.executeUpdate();
        }
    }
                        
        
}