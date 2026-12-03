package visao;

import java.sql.SQLException;

public abstract class MenuBase {

    protected abstract String titulo();
    protected abstract void mostrarOpcoes();
    protected abstract void tratarOpcao(int opcao);

    protected String textoSair() {
        return "Voltar";
    }

    public void executar() {
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("=== " + titulo() + " ===");
            mostrarOpcoes();
            System.out.println("0 - " + textoSair());

            opcao = Entrada.lerInteiro("Opção: ");

            if (opcao != 0) {
                tratarOpcao(opcao);
            }
        }
    }

    protected void tratarErroBanco(SQLException e) {
        System.out.println("Erro no banco de dados: " + e.getMessage());
    }

    protected boolean violouRestricao(SQLException e) {
        return e.getSQLState() != null && e.getSQLState().startsWith("23");
    }
}