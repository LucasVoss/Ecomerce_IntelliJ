import Controller.ClienteController;
import Model.Cliente;
import Model.Estoque;
import Model.Produto;
import View.ConsoleView;
import java.util.ArrayList;
import java.util.List;

public class Main{

    static ConsoleView tela = new ConsoleView();

    static ClienteController clienteController = new ClienteController();

    List<Produto> produtos = new ArrayList<>();
    List<Estoque> estoques = new ArrayList<>();

    void main(String[] args) {
        menuInicial();
    }

    static void menuInicial() {
        int opcao = -1;

        tela.titulo("LOJA");
        tela.mensagem("1 - Criar login");
        tela.mensagem("2 - Entrar");
        tela.mensagem("0 - Sair");
        opcao = tela.lerNumero("Escolha uma opção: ");

        switch (opcao) {
            case 1:
                criarLogin();
                break;
            case 2:
                entrar();
                break;
            case 0:
                tela.mensagem("Até logo!");
                break;
            default:
                tela.erro("Opção inválida");
        }
    }

    static void criarLogin() {

        tela.titulo("CRIAR LOGIN");
        String nome = tela.lerTexto("Nome: ");
        String cpf = tela.lerTexto("CPF: ");
        String email = tela.lerTexto("Email: ");
        String senha = tela.lerTexto("Senha: ");
        String cidade = tela.lerTexto("Cidade: ");
        String estado = tela.lerTexto("Estado (sigla, " + "ex: SP): ").toUpperCase();

        clienteController.criarLogin(nome, cpf, email, senha, cidade, estado);

    }

    static void entrar() {
        tela.titulo("ENTRAR");
        String email = tela.lerTexto("Email: ");
        String senha = tela.lerTexto("Senha: ");

        Cliente cliente = clienteController.entrar(email, senha);
        if (cliente != null) {
            System.out.println("Login deu certo");
            menuInicial();
        }
    }

}