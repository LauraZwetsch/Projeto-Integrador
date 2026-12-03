package visao;

import dao.AdministradorDAO;
import dao.ClienteDAO;
import dao.FilmeDAO;
import dao.SerieDAO;
import modelo.Administrador;
import modelo.Cliente;
import modelo.Filme;
import modelo.Serie;
import java.sql.SQLException;
import java.util.List;

public class MenuConsultas extends MenuBase {

    protected String titulo() {
        return "Consultas";
    }

    protected void mostrarOpcoes() {
        System.out.println("1 - Buscar administradores pelo nome");
        System.out.println("2 - Buscar clientes pelo nome");
        System.out.println("3 - Buscar filmes por ano de lançamento");
        System.out.println("4 - Buscar séries pelo título");
        System.out.println("5 - Listar clientes com seus planos");
    }

    protected void tratarOpcao(int opcao) {
        try {
            switch (opcao) {

                case 1:
                    List<Administrador> administradores =
                            new AdministradorDAO().buscarPorNome(
                                    Entrada.lerTexto("Nome do administrador: "));

                    if (administradores.isEmpty()) {
                        System.out.println("Nenhum administrador encontrado.");
                    }

                    for (int i = 0; i < administradores.size(); i++) {
                        Administrador a = administradores.get(i);
                        System.out.println(a.getId_admin() + " - " + a.getNome());
                    }
                    break;

                case 2:
                    List<Cliente> clientes =
                            new ClienteDAO().buscarPorNome(
                                    Entrada.lerTexto("Nome do cliente: "));

                    if (clientes.isEmpty()) {
                        System.out.println("Nenhum cliente encontrado.");
                    }

                    for (int i = 0; i < clientes.size(); i++) {
                        Cliente c = clientes.get(i);
                        System.out.println(c.getId_cliente() + " - " + c.getNome()
                                + " | Plano: " + c.getPlano().getNome());
                    }
                    break;

                case 3:
                    int ano = Entrada.lerInteiro("Ano de lançamento: ");
                    List<Filme> filmesAno = new FilmeDAO().buscarPorAno(ano);

                    if (filmesAno.isEmpty()) {
                        System.out.println("Nenhum filme encontrado nesse ano.");
                    }

                    for (int i = 0; i < filmesAno.size(); i++) {
                        Filme f = filmesAno.get(i);
                        System.out.println(f.getId_filme() + " - " + f.getTitulo() + " (" + f.getAno_lancamento() + ")");
                    }
                    break;

                case 4:
                    List<Serie> series =
                            new SerieDAO().buscarPorTitulo(
                                    Entrada.lerTexto("Título da série: "));

                    if (series.isEmpty()) {
                        System.out.println("Nenhuma série encontrada.");
                    }

                    for (int i = 0; i < series.size(); i++) {
                        Serie s = series.get(i);
                        System.out.println(s.getId_serie() + " - " + s.getTitulo());
                    }
                    break;

                case 5:
                    List<Cliente> clientesJoin = new ClienteDAO().listarClientesComPlano();
                    if (clientesJoin.isEmpty()) {
                         System.out.println("Nenhum cliente encontrado.");
                    }

                    for (int i = 0; i < clientesJoin.size(); i++) {
                        Cliente c = clientesJoin.get(i);
                        System.out.println(c.getId_cliente() + " - " + c.getNome() + " | Plano: " + c.getPlano().getNome());
                    }
                    break;

                default:
                    System.out.println("Opção inválida.");
            }

        } catch (SQLException e) {
            tratarErroBanco(e);
        }
    }
}