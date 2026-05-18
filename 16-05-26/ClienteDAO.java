package cadastro.dao;

import cadastro.model.Cliente;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * ClienteDAO — acesso ao banco de dados.
 * Operações: inserir, listar, buscar, atualizar, excluir.
 */
public class ClienteDAO {

    // ---- CREATE ----
    public boolean inserir(Cliente c) {
        String sql = "INSERT INTO clientes (nome, email, telefone, cpf, endereco, cidade, uf) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection con = Conexao.getConexao();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, c.getNome());
            ps.setString(2, c.getEmail());
            ps.setString(3, c.getTelefone());
            ps.setString(4, c.getCpf());
            ps.setString(5, c.getEndereco());
            ps.setString(6, c.getCidade());
            ps.setString(7, c.getUf());
            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) c.setId(rs.getInt(1));
            return true;

        } catch (SQLException e) {
            System.err.println("Erro ao inserir cliente: " + e.getMessage());
            return false;
        }
    }

    // ---- READ (todos) ----
    public List<Cliente> listarTodos() {
        List<Cliente> lista = new ArrayList<>();
        String sql = "SELECT * FROM clientes ORDER BY nome";
        try (Connection con = Conexao.getConexao();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) lista.add(mapear(rs));

        } catch (SQLException e) {
            System.err.println("Erro ao listar clientes: " + e.getMessage());
        }
        return lista;
    }

    // ---- READ (por ID) ----
    public Cliente buscarPorId(int id) {
        String sql = "SELECT * FROM clientes WHERE id = ?";
        try (Connection con = Conexao.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapear(rs);

        } catch (SQLException e) {
            System.err.println("Erro ao buscar cliente: " + e.getMessage());
        }
        return null;
    }

    // ---- UPDATE ----
    public boolean atualizar(Cliente c) {
        String sql = "UPDATE clientes SET nome=?, email=?, telefone=?, endereco=?, cidade=?, uf=? WHERE id=?";
        try (Connection con = Conexao.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, c.getNome());
            ps.setString(2, c.getEmail());
            ps.setString(3, c.getTelefone());
            ps.setString(4, c.getEndereco());
            ps.setString(5, c.getCidade());
            ps.setString(6, c.getUf());
            ps.setInt   (7, c.getId());
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Erro ao atualizar cliente: " + e.getMessage());
            return false;
        }
    }

    // ---- DELETE ----
    public boolean excluir(int id) {
        String sql = "DELETE FROM clientes WHERE id = ?";
        try (Connection con = Conexao.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Erro ao excluir cliente: " + e.getMessage());
            return false;
        }
    }

    // ---- Auxiliar: mapear ResultSet → Cliente ----
    private Cliente mapear(ResultSet rs) throws SQLException {
        Cliente c = new Cliente();
        c.setId       (rs.getInt   ("id"));
        c.setNome     (rs.getString("nome"));
        c.setEmail    (rs.getString("email"));
        c.setTelefone (rs.getString("telefone"));
        c.setCpf      (rs.getString("cpf"));
        c.setEndereco (rs.getString("endereco"));
        c.setCidade   (rs.getString("cidade"));
        c.setUf       (rs.getString("uf"));
        return c;
    }
}
