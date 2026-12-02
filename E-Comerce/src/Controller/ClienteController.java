package Controller;

import Model.Cliente;
import Model.Endereco;
import Model.Produto;
import View.ClienteView;

import java.util.ArrayList;
import java.util.List;

public class ClienteController {

    private ClienteView view = new ClienteView();

    private List<Cliente> clientes = new ArrayList <>();

    public Cliente criarLogin(String nome, String cpf, String email,
                              String senha, String cidade, String estado){
        for(Cliente existente : clientes){
            if (existente.getEmail().equals(email)){
                view.emailJaCadastrado(email);
                return null;
            }
        }

        Endereco endereco = new Endereco("", "", cidade,"",
                "", estado, "", 0);
        Cliente cliente = new Cliente(cpf, nome, email, "", "", 0, endereco, senha);

        if (cliente.getCpf() == null || cliente.getCpf(). length() !=11){
            view.cadastroInvalido(cliente);
            return null;
        }

        if(cliente.getEmail() == null || !cliente.getEmail().contains("@")){
            view.cadastroInvalido(cliente);
            return null;
        }

        clientes.add(cliente);
        view.cadastroConcluido(cliente);
        return cliente;
    }

    public Cliente entrar(String email, String senha){
        for(Cliente existentes : clientes){
            if (existentes.fazerLogin(email, senha)){
                view.loginConcluido(existentes);
                return existentes;
            }
        }

        view.loginInvalido();
        return null;
    }

    public void adicionarAoCarrinho(Cliente cliente, Produto produto){
        if(cliente.addCarrinho(produto)){
            view.produtoAdicionado(cliente, produto);
        }else {
            view.semEstoque(produto);
        }
    }



}
