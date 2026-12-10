package model;

import java.util.ArrayList;

public class Fornecedor extends PessoaJuridica{
    
    private ArrayList<Produto> produtos;

    public Fornecedor(String cnpj, String razaoSocial, String nomeFantasia, Endereco endereco) {        
        super(cnpj, razaoSocial, nomeFantasia, endereco);
        this.produtos = new ArrayList<>();
    }

    public ArrayList<Produto> getProdutos() {
        return produtos;
    }

    public void setProdutos(ArrayList<Produto> produtos) {
        this.produtos = produtos;
    }
}
