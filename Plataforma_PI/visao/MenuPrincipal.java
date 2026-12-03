package visao;

public class MenuPrincipal extends MenuBase {

    private final MenuBase[] menus = {
        new MenuAdministrador(),
        new MenuCliente(),
        new MenuFilme(),
        new MenuSerie(),
        new MenuConsultas()
    };

    protected String titulo() {
        return "Plataforma de Streaming";
    }

    protected String textoSair() {
        return "Sair";
    }

    protected void mostrarOpcoes() {
        for (int i = 0; i < menus.length; i++) {
            System.out.println((i + 1) + " - " + menus[i].titulo());
        }
    }

    protected void tratarOpcao(int opcao) {
        if (opcao >= 1 && opcao <= menus.length) {
            menus[opcao - 1].executar();
        } else {
            System.out.println("Opção inválida.");
        }
    }
}