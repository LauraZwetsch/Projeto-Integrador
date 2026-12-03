import conexao.ConexaoBD;
import visao.MenuPrincipal;

import java.sql.SQLException;

public class Main {

    public static void main(String[] args) {

        try {
            ConexaoBD.getConexao().close();
            System.out.println("Conectado ao banco PLATAFORMA.");

        } catch (SQLException e) {
            System.out.println("Não foi possível conectar ao MySQL: " + e.getMessage());
            return;
        }

        new MenuPrincipal().executar();

        System.out.println("Até logo!");
    }
}