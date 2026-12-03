package visao;

import dao.SerieDAO;
import modelo.Serie;
import java.sql.SQLException;
import java.util.List;

public class MenuSerie extends MenuCRUD {

    private final SerieDAO dao = new SerieDAO();

    protected String titulo() {
        return "Séries";
    }

    protected void cadastrar() throws SQLException {
        String titulo = Entrada.lerTexto("Título: ");
        int ano = Entrada.lerInteiro("Ano de lançamento: ");
        int classificacao = Entrada.lerInteiro("Classificação: ");
        int id = Entrada.lerInteiro("ID da série: ");
        int temporadas = Entrada.lerInteiro("Quantidade de temporadas: ");
        int episodios = Entrada.lerInteiro("Quantidade de episódios: ");

        dao.inserir(new Serie(titulo, ano, classificacao, id, temporadas, episodios));

        System.out.println("Série cadastrada.");
    }

    protected void listar() throws SQLException {
        List<Serie> lista = dao.listarTodos();

        if (lista.isEmpty()) {
            System.out.println("Nenhuma série cadastrada.");
        }

        for (int i = 0; i < lista.size(); i++) {
            imprimir(lista.get(i));
        }
    }

    protected void buscar() throws SQLException {
        int id = Entrada.lerInteiro("ID da série: ");
        Serie s = dao.buscarPorId(id);

        if (s == null) {
            System.out.println("Série não encontrada.");
        } else {
            imprimir(s);
        }
    }

    protected void alterar() throws SQLException {
        int id = Entrada.lerInteiro("ID da série: ");
        Serie s = dao.buscarPorId(id);

        if (s == null) {
            System.out.println("Série não encontrada.");
            return;
        }

        s.setTitulo(Entrada.manterTexto("Título", s.getTitulo()));
        s.setAno_lancamento(Entrada.manterInteiro("Ano", s.getAno_lancamento()));
        s.setClassificacao(Entrada.manterInteiro("Classificação", s.getClassificacao()));
        s.setTemporadas(Entrada.manterInteiro("Temporadas", s.getTemporadas()));
        s.setEpisodios(Entrada.manterInteiro("Episódios", s.getEpisodios()));

        if (dao.atualizar(s)) {
            System.out.println("Série alterada.");
        }
    }

    protected void excluir() throws SQLException {
        int id = Entrada.lerInteiro("ID da série: ");
        Serie s = dao.buscarPorId(id);

        if (s == null) {
            System.out.println("Série não encontrada.");
            return;
        }

        if (Entrada.confirmar("Confirmar a exclusão?")) {
            if (dao.excluir(id)) {
                System.out.println("Série excluída.");
            } else {
                System.out.println("Série não encontrada.");
            }
        }
    }

    private void imprimir(Serie s) {
        System.out.println(s.getId_serie() + " - " + s.getTitulo() + " (" + s.getAno_lancamento() + ") | " + s.getClassificacao() + " | " + s.getTemporadas() + " temporadas | " + s.getEpisodios() + " episódios");
    }
}