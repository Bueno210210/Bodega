package model;

import java.time.LocalDate;
import java.util.ArrayList;

public class Cliente extends PessoaFisica{

    private ArrayList<Pedido> pedidos;

    public Cliente(String nome, String cpf, LocalDate dataNascimento, Endereco endereco) {
        super(nome, cpf, dataNascimento, endereco);
        this.pedidos = new ArrayList<>();
    }
    
    public void fazerPedido(Pedido pedido)
    {
        if(pedido == null)
            throw new IllegalArgumentException("O pedido nao pode ser nulo");
        
        if(pedido.getProdutos().isEmpty())
            throw new IllegalArgumentException("Nao e possivel fazer um pedido sem produtos");
        
        int idade = LocalDate.now().getYear() - getDataNascimento().getYear();
                
        if(idade < 18) 
        {
            ArrayList<Produto> produtos = pedido.getProdutos();
            
            for(Produto p : produtos)            
                if(p.getClass().getName().equals("model.Bebida"))                        
                    if(((Bebida)p).isAlcoolico())                    
                        throw new IllegalArgumentException("Nao e permitido vender bebidas alcoolicas para menores de idade");
        }  
        
        pedidos.add(pedido);
    }
      
    public void setId(int id)
    {
        this.id = id;
    }
    
    public void excluirPedido(Pedido pedido)
    {
        if(pedidos.contains(pedido))
            pedidos.remove(pedido);
    }
    
    public ArrayList<Pedido> listarPedidos()
    {
        return pedidos;
    }
    
}
