package visao;

import dao.ClienteDAO;
import modelo.Cliente;
import modelo.Plano;
import java.sql.SQLException;
import java.util.List;

public class MenuCliente extends MenuCRUD {

    private final ClienteDAO dao = new ClienteDAO();

    protected String titulo() {
        return "Clientes";
    }

    protected void cadastrar() throws SQLException {
        int id = Entrada.lerInteiro("ID do cliente: ");
        String nome = Entrada.lerTexto("Nome: ");
        String senha = Entrada.lerTexto("Senha: ");

        System.out.println("Escolha o plano:");
        System.out.println("1 - Básico");
        System.out.println("2 - Prata");
        System.out.println("3 - Ouro");

        int opcao = Entrada.lerInteiro("Opção: ");

        while (opcao < 1 || opcao > 3) {
            System.out.println("Opção inválida.");
            opcao = Entrada.lerInteiro("Opção: ");
        }

        Plano plano;

        switch (opcao) {
            case 1:
                plano = new Plano(1, "Básico");
                break;
            case 2:
                plano = new Plano(2, "Prata");
                break;
            default:
                plano = new Plano(3, "Ouro");
        }

        dao.inserir(new Cliente(id, nome, senha, plano));
        System.out.println("Cliente cadastrado.");
    }

    protected void listar() throws SQLException {
        List<Cliente> lista = dao.listarTodos();

        if (lista.isEmpty()) {
            System.out.println("Nenhum cliente cadastrado.");
        }

        for (int i = 0; i < lista.size(); i++) {
            imprimir(lista.get(i));
        }
    }

    protected void buscar() throws SQLException {
        int id = Entrada.lerInteiro("ID do cliente: ");
        Cliente c = dao.buscarPorId(id);

        if (c == null) {
            System.out.println("Cliente não encontrado.");
        } else {
            imprimir(c);
        }
    }

    protected void alterar() throws SQLException {
        int id = Entrada.lerInteiro("ID do cliente: ");
        Cliente c = dao.buscarPorId(id);

        if (c == null) {
            System.out.println("Cliente não encontrado.");
            return;
        }

        c.setNome(Entrada.manterTexto("Nome", c.getNome()));
        c.setSenha(Entrada.manterTexto("Senha", c.getSenha()));

        if (Entrada.confirmar("Deseja trocar o seu plano atual (" + c.getPlano().getNome() + ")?")) {

            System.out.println("Escolha o novo plano:");
            System.out.println("1 - Básico");
            System.out.println("2 - Prata");
            System.out.println("3 - Ouro");

            int opcao = Entrada.lerInteiro("Opção: ");

            while (opcao < 1 || opcao > 3) {
                System.out.println("Opção inválida.");
                opcao = Entrada.lerInteiro("Opção: ");
            }

            switch (opcao) {
                case 1:
                    c.setPlano(new Plano(1, "Básico"));
                    break;
                case 2:
                    c.setPlano(new Plano(2, "Prata"));
                    break;
                default:
                    c.setPlano(new Plano(3, "Ouro"));
            }
        }

        if (dao.atualizar(c)) {
            System.out.println("Cliente alterado.");
        }
    }

    protected void excluir() throws SQLException {
        int id = Entrada.lerInteiro("ID do cliente: ");

        if (Entrada.confirmar("Confirmar a exclusão?")) {
            if (dao.excluir(id)) {
                System.out.println("Cliente excluído.");
            } else {
                System.out.println("Cliente não encontrado.");
            }
        }
    }

    private void imprimir(Cliente c) {
        System.out.println(c.getId_cliente() + " - " + c.getNome() + " | Plano: " + c.getPlano().getNome());
    }
}