package visao;

import dao.AdministradorDAO;
import modelo.Administrador;
import java.sql.SQLException;
import java.util.List;

public class MenuAdministrador extends MenuCRUD {

    private final AdministradorDAO dao = new AdministradorDAO();

    protected String titulo() {
        return "Administradores";
    }

    protected void cadastrar() throws SQLException {
        int id = Entrada.lerInteiro("ID: ");
        String nome = Entrada.lerTexto("Nome: ");
        String senha = Entrada.lerTexto("Senha: ");

        dao.inserir(new Administrador(id, nome, senha));

        System.out.println("Administrador cadastrado.");
    }

    protected void listar() throws SQLException {
        List<Administrador> lista = dao.listarTodos();

        if (lista.isEmpty()) {
            System.out.println("Nenhum administrador cadastrado.");
        }

        for (int i = 0; i < lista.size(); i++) {
            imprimir(lista.get(i));
        }
    }

    protected void buscar() throws SQLException {
        int id = Entrada.lerInteiro("ID: ");
        Administrador a = dao.buscarPorId(id);

        if (a == null) {
            System.out.println("Administrador não encontrado.");
        } else {
            imprimir(a);
        }
    }

    protected void alterar() throws SQLException {
        int id = Entrada.lerInteiro("ID do administrador: ");
        Administrador a = dao.buscarPorId(id);

        if (a == null) {
            System.out.println("Administrador não encontrado.");
            return;
        }

        a.setNome(Entrada.manterTexto("Nome", a.getNome()));
        a.setSenha(Entrada.manterTexto("Senha", a.getSenha()));

        if (dao.atualizar(a)) {
            System.out.println("Administrador alterado.");
        }
    }

    protected void excluir() throws SQLException {
        int id = Entrada.lerInteiro("ID do administrador: ");

        if (Entrada.confirmar("Confirmar a exclusão?")) {
            if (dao.excluir(id)) {
                System.out.println("Administrador excluído.");
            } else {
                System.out.println("Administrador não encontrado.");
            }
        }
    }

    private void imprimir(Administrador a) {
        System.out.println(a.getId_admin() + " - " + a.getNome());
    }
}