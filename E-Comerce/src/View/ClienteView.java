package View;

import Model.Cliente;
import Model.Pedido;
import Model.Produto;
import jdk.jshell.execution.JdiInitiator;

public class ClienteView extends PessoaView {

    public void emailJaCadastrado(String email){
        erro("Já existe uma conta com esse e-mail " + email + ".");
    }

    public void loginConcluido(Cliente cliente){
        mensagem("Bem vindo(a)" + cliente.getNome() + "!");
    }

    public void loginInvalido(){
        erro("email ou senha incorretos");

    }

    public void produtoAdicionado(Cliente cliente, Produto produto){
        mensagem(produto.getNome() + " adicionado ao carrinho.");
    }

    public void semEstoque(Produto produto){
        erro("Não há mais estoque de " + produto.getNome()+ ".");
    }

    //Mostrar Carrinho

    public void compraConcluida(Pedido pedido){
        mensagem("Pedido " + pedido.getCodigo() + "criado com "
                + pedido.getQuantidade() + "Item(ns). Total: "
                + dinheiro(pedido.getPrecoTotal()));
    }

}
