package model;

import java.time.LocalDate;
import java.util.ArrayList;
import model.enums.EFormaPagamento;

public class Pedido {    
    private int id;
    private ArrayList<Produto> produtos;
    private float valor;
    private LocalDate data;
    private EFormaPagamento pagamento;    

    public Pedido(ArrayList<Produto> produtos, float valor, LocalDate data, EFormaPagamento pagamento) {

        validarPedido();

        this.produtos = produtos;
        this.valor = valor;
        this.data = data;
        this.pagamento = pagamento;
        
    }   

    private void validarPedido()
    {
        validarProdutos();
        validarValor();
        validarData();
        validarPagamento();        
    }

    private void validarProdutos()
    {
        if(produtos == null || produtos.isEmpty())
            throw new IllegalArgumentException("Nao e possivel criar um pedido sem produtos");
    }

    private void validarValor()
    {
        if(valor <= 0)
            throw new IllegalArgumentException("O valor do pedido deve ser maior que zero");
    }

    private void validarData()
    {
        if(data == null)
            throw new IllegalArgumentException("A data do pedido nao pode ser nula");

        if(data.isAfter(LocalDate.now()))
            throw new IllegalArgumentException("A data do pedido nao pode ser futura");
    }

    private void validarPagamento()
    {
        if(pagamento == null)
            throw new IllegalArgumentException("A forma de pagamento nao pode ser nula");
    }

    public int getId() {
        return id;
    }    

    public ArrayList<Produto> getProdutos() {
        return produtos;
    }

    public void setProdutos(ArrayList<Produto> produtos) {
        validarProdutos();
        this.produtos = produtos;
    }

    public float getValor() {
        return valor;
    }

    public void setValor(float valor) {
        validarValor();
        this.valor = valor;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        validarData();
        this.data = data;
    }

    public EFormaPagamento getPagamento() {
        return pagamento;
    }

    public void setPagamento(EFormaPagamento pagamento) {
        validarPagamento();
        this.pagamento = pagamento;
    }
        
}
