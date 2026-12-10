package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.ArrayList;
import model.Endereco;
import model.Funcionario;
import model.enums.EUf;

public class FuncionarioDAO {

    public void salvar(Funcionario funcionario) throws SQLException {
        String sql = "INSERT INTO funcionario "
                + "(salario, cargaMensal, nome, cpf, data_nascimento, endereco_id) "
                + "VALUES (?,?,?,?,?,?)";

        String sqlEndereco = "INSERT INTO endereco "
                + "(cep, rua, numero, bairro, cidade, uf, complemento) "
                + "VALUES (?,?,?,?,?,?,?)";

        try (Connection conn = DbConnection.getConexao();
             PreparedStatement query = conn.prepareStatement(sql)) {

            try (PreparedStatement queryEndereco = conn.prepareStatement(sqlEndereco, Statement.RETURN_GENERATED_KEYS)) {
                queryEndereco.setString(1, funcionario.getEndereco().getCep());
                queryEndereco.setString(2, funcionario.getEndereco().getRua());
                queryEndereco.setString(3, funcionario.getEndereco().getNumero());
                queryEndereco.setString(4, funcionario.getEndereco().getBairro());
                queryEndereco.setString(5, funcionario.getEndereco().getCidade());
                queryEndereco.setString(6, funcionario.getEndereco().getUf().toString());
                queryEndereco.setString(7, funcionario.getEndereco().getComplemento());

                int linhasAfetadas = queryEndereco.executeUpdate();

                if (linhasAfetadas == 1) {
                    try (ResultSet resultado = queryEndereco.getGeneratedKeys()) {
                        if (resultado.next()) {
                            int idCriado = resultado.getInt(1);
                            query.setInt(6, idCriado);
                        }
                    }
                }
            }

            query.setFloat(1, funcionario.getSalario());
            query.setShort(2, funcionario.getCargaMensal());
            query.setString(3, funcionario.getNome());
            query.setString(4, funcionario.getCpf());
            query.setString(5, funcionario.getDataNascimento().toString());

            query.executeUpdate();
        }
    }

    public ArrayList<Funcionario> listar() throws SQLException {
        ArrayList<Funcionario> funcionarios = new ArrayList<>();

        String sql = "SELECT * FROM funcionario";
        String cmdEndereco = "SELECT * FROM endereco WHERE id = ?";

        try (Connection conexao = DbConnection.getConexao();
             PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                int id = rs.getInt("id");
                int idEndereco = rs.getInt("endereco_id");
                float salario = rs.getFloat("salario");
                short cargaMensal = rs.getShort("cargaMensal");
                String nome = rs.getString("nome");
                String cpf = rs.getString("cpf");
                LocalDate nascimento = LocalDate.parse(rs.getString("data_nascimento"));

                Endereco endereco = null;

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

                            endereco = new Endereco(cep, rua, bairro, numero, cidade, euf, complemento);
                        }
                    }
                }

                Funcionario funcionario = new Funcionario(salario, cargaMensal, nome, cpf, nascimento, endereco);
                funcionario.setId(id);

                funcionarios.add(funcionario);
            }
        }

        return funcionarios;
    }
}