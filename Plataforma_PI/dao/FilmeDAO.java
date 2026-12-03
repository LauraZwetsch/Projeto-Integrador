package dao;

import conexao.ConexaoBD;
import modelo.Filme;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class FilmeDAO implements DAO<Filme>{

    static final String COLUNAS = "id_filme, titulo, ano_lancamento, classificacao, duracao_min";
    private static final String SELECT_BASE = "SELECT " + COLUNAS + " FROM filme";

    public void inserir(Filme filme) throws SQLException {
        String sql = "INSERT INTO filme (id_filme, titulo, ano_lancamento, classificacao, duracao_min) " + "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = ConexaoBD.getConexao();
            PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, filme.getId_filme());
            ps.setString(2, filme.getTitulo());
            ps.setInt(3, filme.getAno_lancamento());
            ps.setInt(4, filme.getClassificacao());
            ps.setInt(5, filme.getDuracao_min());
            ps.executeUpdate();
        }
    }

    public List<Filme> listarTodos() throws SQLException {
        return buscarLista(SELECT_BASE + " ORDER BY id_filme", null);
    }

    public Filme buscarPorId(int id) throws SQLException {
        String sql = SELECT_BASE + " WHERE id_filme = ?";
        try (Connection con = ConexaoBD.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return montarFilme(rs);
                }
            }
        }

        return null;
    }

    public boolean atualizar(Filme filme) throws SQLException {
        String sql = "UPDATE filme SET titulo = ?, ano_lancamento = ?, " + "classificacao = ?, duracao_min = ? WHERE id_filme = ?";

        try (Connection con = ConexaoBD.getConexao();
            PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, filme.getTitulo());
            ps.setInt(2, filme.getAno_lancamento());
            ps.setInt(3, filme.getClassificacao());
            ps.setInt(4, filme.getDuracao_min());
            ps.setInt(5, filme.getId_filme());

            return ps.executeUpdate() > 0;
        }
    }

    public boolean excluir(int id) throws SQLException {
        String sql = "DELETE FROM filme WHERE id_filme = ?";
        try (Connection con = ConexaoBD.getConexao();
            PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;
        }
    }

    private List<Filme> buscarLista(String sql, String parametro) throws SQLException {
        List<Filme> lista = new ArrayList<>();

        try (Connection con = ConexaoBD.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {

            if (parametro != null) {
                ps.setString(1, parametro);
            }

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(montarFilme(rs));
                }
            }
        }

        return lista;
    }

    static Filme montarFilme(ResultSet rs) throws SQLException {

        Filme filme = new Filme(
                rs.getString("titulo"),
                rs.getInt("ano_lancamento"),
                rs.getInt("classificacao"),
                rs.getInt("id_filme"),
                rs.getInt("duracao_min")
        );

        return filme;
    }

    public List<Filme> buscarPorAno(int ano) throws SQLException {
        String sql = SELECT_BASE + " WHERE ano_lancamento = ? ORDER BY titulo";
        List<Filme> lista = new ArrayList<>();

        try (Connection con = ConexaoBD.getConexao();
            PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, ano);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                lista.add(montarFilme(rs));
                }
            }
        }

        return lista;
    }
}