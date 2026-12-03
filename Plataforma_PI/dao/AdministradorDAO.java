package dao;

import conexao.ConexaoBD;
import modelo.Administrador;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AdministradorDAO implements DAO<Administrador>{

    static final String COLUNAS = "id_admin, nome, senha";
    private static final String SELECT_BASE = "SELECT " + COLUNAS + " FROM administrador";

    public void inserir(Administrador administrador) throws SQLException {
        String sql = "INSERT INTO administrador (id_admin, nome, senha) VALUES (?, ?, ?)";
        try (Connection con = ConexaoBD.getConexao();
            PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, administrador.getId_admin());
            ps.setString(2, administrador.getNome());
            ps.setString(3, administrador.getSenha());
            ps.executeUpdate();
        }
    }

    public List<Administrador> listarTodos() throws SQLException {
        return buscarLista(SELECT_BASE + " ORDER BY id_admin", null);
    }

    public Administrador buscarPorId(int id) throws SQLException {
        String sql = SELECT_BASE + " WHERE id_admin = ?";
        try (Connection con = ConexaoBD.getConexao();
            PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return montarAdministrador(rs);
                }
            }
        }

        return null;
    }

    public boolean atualizar(Administrador administrador) throws SQLException {
        String sql = "UPDATE administrador SET nome = ?, senha = ? WHERE id_admin = ?";
        try (Connection con = ConexaoBD.getConexao();
            PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, administrador.getNome());
            ps.setString(2, administrador.getSenha());
            ps.setInt(3, administrador.getId_admin());

            return ps.executeUpdate() > 0;
        }
    }

    public boolean excluir(int id) throws SQLException {
        String sql = "DELETE FROM administrador WHERE id_admin = ?";
        try (Connection con = ConexaoBD.getConexao();
            PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;
        }
    }

    public List<Administrador> buscarPorNome(String trecho) throws SQLException {
        String sql = SELECT_BASE + " WHERE nome LIKE ? ORDER BY nome";
        return buscarLista(sql, "%" + trecho + "%");
    }

    private List<Administrador> buscarLista(String sql, String parametro) throws SQLException {
        List<Administrador> lista = new ArrayList<>();
        try (Connection con = ConexaoBD.getConexao();
            PreparedStatement ps = con.prepareStatement(sql)) {

            if (parametro != null) {
                ps.setString(1, parametro);
            }

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(montarAdministrador(rs));
                }
            }
        }

        return lista;
    }

    static Administrador montarAdministrador(ResultSet rs) throws SQLException {

        Administrador administrador = new Administrador(
                rs.getInt("id_admin"),
                rs.getString("nome"),
                rs.getString("senha")
        );

        return administrador;
    }
}