package View;

import Model.Cliente;
import Model.Pessoa;

public class PessoaView extends ConsoleView{

    public void cadastroConcluido(Pessoa pessoa){
        mensagem(pessoa.getNome() + "cadastrado(a) com sucesso");
    }

    public void cadastroInvalido(Pessoa pessoa){
        erro("Cadastro de " + pessoa.getNome() + "invalido. " +
                "Confira o CPF (11 Digitos) e o e-mail.");
    }

    public void carrinhoVazio(Cliente cliente){
        erro("O carrinho de " + cliente.getNome() + " esta vazio.");
    }

}
