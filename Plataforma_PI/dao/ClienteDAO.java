package dao;

import conexao.ConexaoBD;
import modelo.Cliente;
import modelo.Plano;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAO implements DAO<Cliente>{

    static final String COLUNAS = "c.id_cliente AS cliente_id, c.nome AS cliente_nome, " + "c.senha, p.id_plano AS plano_id, p.nome AS plano_nome";
    private static final String SELECT_BASE = "SELECT " + COLUNAS + " FROM cliente c JOIN plano p ON c.id_plano = p.id_plano";

    public void inserir(Cliente cliente) throws SQLException {
        String sql = "INSERT INTO cliente (id_cliente, nome, senha, id_plano) VALUES (?, ?, ?, ?)";
        try (Connection con = ConexaoBD.getConexao();
            PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, cliente.getId_cliente());
            ps.setString(2, cliente.getNome());
            ps.setString(3, cliente.getSenha());
            ps.setInt(4, cliente.getPlano().getId_plano());
            ps.executeUpdate();
        }
    }

    public List<Cliente> listarTodos() throws SQLException {
        return buscarLista(SELECT_BASE + " ORDER BY c.id_cliente", null);
    }

    public Cliente buscarPorId(int id) throws SQLException {
        String sql = SELECT_BASE + " WHERE c.id_cliente = ?";
        try (Connection con = ConexaoBD.getConexao();
            PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return montarCliente(rs);
                }
            }
        }
        
        return null;
    }

    public boolean atualizar(Cliente cliente) throws SQLException {
        String sql = "UPDATE cliente SET nome = ?, senha = ?, id_plano = ? WHERE id_cliente = ?";
        try (Connection con = ConexaoBD.getConexao();
            PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, cliente.getNome());
            ps.setString(2, cliente.getSenha());
            ps.setInt(3, cliente.getPlano().getId_plano());
            ps.setInt(4, cliente.getId_cliente());

            return ps.executeUpdate() > 0;
        }
    }

public boolean excluir(int id) throws SQLException {

    try (Connection con = ConexaoBD.getConexao()) {

        String sql = "DELETE FROM AVALIACAO WHERE id_conteudoAssistido IN " + "(SELECT id_conteudoAssistido FROM CONTEUDO_ASSISTIDO " + "WHERE id_perfil IN (SELECT id_perfil FROM PERFIL_CLIENTE WHERE id_cliente = ?))";

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }

        sql = "DELETE FROM CONTEUDO_ASSISTIDO WHERE id_perfil IN " + "(SELECT id_perfil FROM PERFIL_CLIENTE WHERE id_cliente = ?)";

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }

        sql = "DELETE FROM PERFIL_CLIENTE WHERE id_cliente = ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }

        sql = "DELETE FROM CLIENTE WHERE id_cliente = ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }
}

    public List<Cliente> buscarPorNome(String trecho) throws SQLException {
        String sql = SELECT_BASE + " WHERE c.nome LIKE ? ORDER BY c.nome";
        return buscarLista(sql, "%" + trecho + "%");
    }

    private List<Cliente> buscarLista(String sql, String parametro) throws SQLException {
        List<Cliente> lista = new ArrayList<>();
        try (Connection con = ConexaoBD.getConexao();
            PreparedStatement ps = con.prepareStatement(sql)) {

            if (parametro != null) {
                ps.setString(1, parametro);
            }

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(montarCliente(rs));
                }
            }
        }

        return lista;
    }

    static Cliente montarCliente(ResultSet rs) throws SQLException {

        Plano plano = new Plano(
                rs.getInt("plano_id"),
                rs.getString("plano_nome")
        );

        Cliente cliente = new Cliente(
                rs.getInt("cliente_id"),
                rs.getString("cliente_nome"),
                rs.getString("senha"),
                plano
        );

        return cliente;
    }

    public List<Cliente> listarClientesComPlano() throws SQLException {
        String sql = SELECT_BASE + " ORDER BY c.id_cliente";
        return buscarLista(sql, null);
    }
}