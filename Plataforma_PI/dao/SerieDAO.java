package dao;

import conexao.ConexaoBD;
import modelo.Serie;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class SerieDAO implements DAO<Serie>{

    static final String COLUNAS = "id_serie, titulo, ano_lancamento, classificacao, temporadas, episodios";

    public void inserir(Serie serie) throws SQLException {

        String sql = "INSERT INTO serie (" + COLUNAS + ") VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = ConexaoBD.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, serie.getId_serie());
            stmt.setString(2, serie.getTitulo());
            stmt.setInt(3, serie.getAno_lancamento());
            stmt.setInt(4, serie.getClassificacao());
            stmt.setInt(5, serie.getTemporadas());
            stmt.setInt(6, serie.getEpisodios());

            stmt.executeUpdate();
        }
    }

    public List<Serie> listarTodos() throws SQLException {

        String sql = "SELECT " + COLUNAS + " FROM serie ORDER BY id_serie";

        return buscarLista(sql, null);
    }

    public Serie buscarPorId(int id) throws SQLException {

        String sql = "SELECT " + COLUNAS + " FROM serie WHERE id_serie = ?";

        try (Connection conn = ConexaoBD.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);

            try (ResultSet rs = stmt.executeQuery()) {

                if (rs.next()) {
                    return montarSerie(rs);
                }
            }
        }

        return null;
    }

    public boolean atualizar(Serie serie) throws SQLException {

    String sql = "UPDATE serie SET titulo = ?, ano_lancamento = ?, classificacao = ?, temporadas = ?, episodios = ? WHERE id_serie = ?";

    try (Connection conn = ConexaoBD.getConexao();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setString(1, serie.getTitulo());
        stmt.setInt(2, serie.getAno_lancamento());
        stmt.setInt(3, serie.getClassificacao());
        stmt.setInt(4, serie.getTemporadas());
        stmt.setInt(5, serie.getEpisodios());
        stmt.setInt(6, serie.getId_serie());

        return stmt.executeUpdate() > 0;
    }
}

    public boolean excluir(int id) throws SQLException {

    String sql = "DELETE FROM serie WHERE id_serie = ?";

    try (Connection conn = ConexaoBD.getConexao();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setInt(1, id);

        return stmt.executeUpdate() > 0;
    }
}

    public List<Serie> buscarPorTitulo(String titulo) throws SQLException {

        String sql = "SELECT " + COLUNAS + " FROM serie WHERE titulo LIKE ? ORDER BY titulo";

        return buscarLista(sql, "%" + titulo + "%");
    }

    private List<Serie> buscarLista(String sql, String parametro) throws SQLException {

        List<Serie> series = new ArrayList<>();

        try (Connection conn = ConexaoBD.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            if (parametro != null) {
                stmt.setString(1, parametro);
            }

            try (ResultSet rs = stmt.executeQuery()) {

                while (rs.next()) {
                    series.add(montarSerie(rs));
                }
            }
        }

        return series;
    }

    static Serie montarSerie(ResultSet rs) throws SQLException {

        return new Serie(
            rs.getString("titulo"),
            rs.getInt("ano_lancamento"),
            rs.getInt("classificacao"),
            rs.getInt("id_serie"),
            rs.getInt("temporadas"),
            rs.getInt("episodios")
        );
    }
}