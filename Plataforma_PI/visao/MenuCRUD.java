package visao;

import java.sql.SQLException;

public abstract class MenuCRUD extends MenuBase {

    protected abstract void cadastrar() throws SQLException;
    protected abstract void listar() throws SQLException;
    protected abstract void buscar() throws SQLException;
    protected abstract void alterar() throws SQLException;
    protected abstract void excluir() throws SQLException;

    @Override
    protected void mostrarOpcoes() {
        System.out.println("1 - Cadastrar");
        System.out.println("2 - Listar todos");
        System.out.println("3 - Buscar por ID");
        System.out.println("4 - Alterar");
        System.out.println("5 - Excluir");
    }

    @Override
    protected void tratarOpcao(int opcao) {
        try {
            switch (opcao) {
                case 1:
                    cadastrar();
                    break;
                case 2:
                    listar();
                    break;
                case 3:
                    buscar();
                    break;
                case 4:
                    alterar();
                    break;
                case 5:
                    excluir();
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        } catch (SQLException e) {
            if (opcao == 5 && violouRestricao(e)) {
                System.out.println("Não foi possível excluir.");
            } else {
                tratarErroBanco(e);
            }
        }
    }
}