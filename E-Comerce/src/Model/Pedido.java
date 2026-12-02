package Model;

import java.util.ArrayList;
import java.util.List;

public class Pedido {
    private static  int contador = 1;
    int quantidade;
    int codigo;
    String notaFiscal;
    double precoTotal;
    Cliente cliente;
    Fornecedor fornecedor;
    Produto produto;
    List<Produto> produtos = new ArrayList<>();
    Pagamento pagamento;
    Endereco endereco;

    public Pedido(Cliente cliente, Endereco endereco) {
        this.codigo = contador;
        contador++;
        this.cliente = cliente;
        this.endereco = endereco;
    }

    public void adicionarItem (Produto produto) {
        produtos.add(produto);
        quantidade = produtos.size();
    }

    public double calcularValorTotal(){
        double soma = 0;
        for (Produto produto : produtos){
            soma = soma + produto.getPreco();
        }
        precoTotal = soma;
        return precoTotal;
    }

    public Fornecedor getFornecedor() {
        return fornecedor;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public Produto getProduto() {
        return produto;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public double getPrecoTotal() {
        return precoTotal;
    }

    public Endereco getEndereco() {
        return endereco;
    }

    public int getCodigo() {
        return codigo;
    }

    public Pagamento getPagamento() {
        return pagamento;
    }

    public String getNotaFiscal() {
        return notaFiscal;
    }

    public void setFornecedor(Fornecedor fornecedor) {
        this.fornecedor = fornecedor;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public void setProduto(Produto produto) {
        this.produto = produto;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
    }

    public void setNotaFiscal(String notaFiscal) {
        this.notaFiscal = notaFiscal;
    }

    public void setPagamento(Pagamento pagamento) {
        this.pagamento = pagamento;
    }

    public void setPrecoTotal(double precoTotal) {
        this.precoTotal = precoTotal;
    }
}