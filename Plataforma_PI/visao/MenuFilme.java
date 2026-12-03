package visao;

import dao.FilmeDAO;
import modelo.Filme;
import java.sql.SQLException;
import java.util.List;

public class MenuFilme extends MenuCRUD {

    private final FilmeDAO dao = new FilmeDAO();

    protected String titulo() {
        return "Filmes";
    }

    protected void cadastrar() throws SQLException {
        String titulo = Entrada.lerTexto("Título: ");
        int ano = Entrada.lerInteiro("Ano de lançamento: ");
        int classificacao = Entrada.lerInteiro("Classificação: ");
        int id = Entrada.lerInteiro("ID do filme: ");
        int duracao = Entrada.lerInteiro("Duração em minutos: ");

        dao.inserir(new Filme(titulo, ano, classificacao, id, duracao));

        System.out.println("Filme cadastrado.");
    }

    protected void listar() throws SQLException {
        List<Filme> lista = dao.listarTodos();

        if (lista.isEmpty()) {
            System.out.println("Nenhum filme cadastrado.");
        }

        for (int i = 0; i < lista.size(); i++) {
            imprimir(lista.get(i));
        }
    }

    protected void buscar() throws SQLException {
        int id = Entrada.lerInteiro("ID do filme: ");
        Filme f = dao.buscarPorId(id);

        if (f == null) {
            System.out.println("Filme não encontrado.");
        } else {
            imprimir(f);
        }
    }

    protected void alterar() throws SQLException {
        int id = Entrada.lerInteiro("ID do filme: ");
        Filme f = dao.buscarPorId(id);

        if (f == null) {
            System.out.println("Filme não encontrado.");
            return;
        }

        f.setTitulo(Entrada.manterTexto("Título", f.getTitulo()));
        f.setAno_lancamento(Entrada.manterInteiro("Ano", f.getAno_lancamento()));
        f.setClassificacao(Entrada.manterInteiro("Classificação", f.getClassificacao()));
        f.setDuracao_min(Entrada.manterInteiro("Duração em minutos", f.getDuracao_min()));

        if (dao.atualizar(f)) {
            System.out.println("Filme alterado.");
        }
    }

    protected void excluir() throws SQLException {
        int id = Entrada.lerInteiro("ID do filme: ");

        if (Entrada.confirmar("Confirmar a exclusão?")) {
            if (dao.excluir(id)) {
                System.out.println("Filme excluído.");
            } else {
                System.out.println("Filme não encontrado.");
            }
        }
    }

    private void imprimir(Filme f) {
        System.out.println(f.getId_filme() + " - " + f.getTitulo() + " (" + f.getAno_lancamento() + ") | " + f.getClassificacao() + " | " + f.getDuracao_min() + " min");
    }
}