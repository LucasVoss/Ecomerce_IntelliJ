package Model;

import java.util.ArrayList;
import java.util.List;

public class Cliente extends Pessoa {

    private String senha;

    List<Produto> carrinho = new ArrayList<>();

    public Cliente(String cpf, String nome, String email, String telefone, String genero, int idade, Endereco endereco,
                   String senha) {
        super(cpf, nome, email, genero, telefone, idade, endereco);
        this.senha = senha;

    }

    public boolean fazerLogin(String email, String senha) {
        return getEmail().equals(email) && this.senha.equals(senha);
    }

    public int quantidadeNoCarrinho(Produto produto) {
        int quantidade = 0;
        for (Produto item : carrinho) {
            if (item == produto) {
                quantidade++;
            }
        }
        return quantidade;
    }

    public boolean addCarrinho(Produto produto) {
        if (quantidadeNoCarrinho(produto) >=
                produto.getEstoque().getQtd()) {
            return false;
        }
        carrinho.add(produto);
        return true;
    }

    public Pedido compra() {
        if (carrinho.isEmpty()) {
            return null;
        }
        Pedido pedido = new Pedido(this, getEndereco());
        for (Produto item : carrinho) {
            pedido.adicionarItem(item);
            item.getEstoque().saida(1);
        }
        pedido.calcularValorTotal();
        carrinho.clear();
        return pedido;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public List<Produto> getCarrinho() {
        return carrinho;
    }

    public void setCarrinho(List<Produto> carrinho) {
        this.carrinho = carrinho;
    }

}
