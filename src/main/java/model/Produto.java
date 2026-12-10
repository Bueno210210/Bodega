package model;

import java.time.LocalDate;
import model.enums.EUnidadeMedida;

public abstract class Produto {
    private int id;
    private String descricao;
    private double preco;
    private String marca;
    private LocalDate validade;
    private short tamanho;
    private EUnidadeMedida unidadeMedida;

    public Produto(String descricao, double preco, String marca, LocalDate validade, short tamanho, EUnidadeMedida unidadeMedida) {
        
        validarProduto(descricao, preco, marca, validade, tamanho, unidadeMedida);
        
        this.descricao = descricao;
        this.preco = preco;
        this.marca = marca;
        this.validade = validade;
        this.tamanho = tamanho;
        this.unidadeMedida = unidadeMedida;
    }
    
    private void validarProduto(
            String descricao, 
            double preco, 
            String marca, 
            LocalDate validade, 
            short tamanho, 
            EUnidadeMedida unidadeMedida )
    {
        validarDescricao(descricao);
        validarPreco(preco);
        validarValidade(validade);
        validarTamanho(tamanho);
        validarUnidadeMedida(unidadeMedida);
        validarMarca(marca);
    }

    private void validarMarca(String marca)
    {
        if(marca == null)
            throw new IllegalArgumentException("A marca não pode ser nula");
        
        if(marca.isEmpty() || marca.isBlank())
            throw new IllegalArgumentException("Informe uma marca");
        
        if(marca.length() < 3)
            throw new IllegalArgumentException("A marca do produto deve ter pelo menos 3 caracters");
    }
    
    private void validarDescricao(String descricao)
    {
        if(descricao == null)
            throw new IllegalArgumentException("A descricao não pode ser nula");
        
        if(descricao.isEmpty() || descricao.isBlank())
            throw new IllegalArgumentException("Informe uma descricao");
        
        if(descricao.length() < 3)
            throw new IllegalArgumentException("A descricao do produto deve ter pelo menos 3 caracters");
    } 
    
    private void validarPreco(double preco)
    {
        if(preco <= 0)
            throw new IllegalArgumentException("O preco deve ser maior que zero.");
    }       
    
    private void validarValidade(LocalDate data)
    {
        if(data == null)
            throw new IllegalArgumentException("A data deve ser informada.");
        
        LocalDate hoje = LocalDate.now();
        
        if(hoje.isAfter(data))
            throw new IllegalArgumentException("O produto esta vencido.");
        
    }
    
    private void validarTamanho(short tamanho)
    {
        if(tamanho <= 0)
            throw new IllegalArgumentException("O tamanho nao pode ser negativo");
        
        if(tamanho > 1000)
            throw new IllegalArgumentException("O tamanho nao pode ultrapasar 1000. Considere alterar a unidade de medida");
    }

    private void validarUnidadeMedida(EUnidadeMedida um)
    {
        if(um == null)
            throw new IllegalArgumentException("A unidade de medida deve ser informada.");

        if(Enum.valueOf(EUnidadeMedida.class, um.name()) == null)
            throw new IllegalArgumentException("A unidade de medida informada nao e valida.");
    }
    
    public int getId() {
        return id;
    } 

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        validarDescricao(descricao);
        this.descricao = descricao;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        validarPreco(preco);
        this.preco = preco;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        validarMarca(marca);
        this.marca = marca;
    }

    public LocalDate getValidade() {
        return validade;
    }

    public void setValidade(LocalDate validade) {
        validarValidade(validade);
        this.validade = validade;
    }

    public short getTamanho() {
        return tamanho;
    }

    public void setTamanho(short tamanho) {
        validarTamanho(tamanho);
        this.tamanho = tamanho;
    }

    public EUnidadeMedida getUnidadeMedida() {
        return unidadeMedida;
    }

    public void setUnidadeMedida(EUnidadeMedida unidadeMedida) {
        validarUnidadeMedida(unidadeMedida);
        this.unidadeMedida = unidadeMedida;
    }
}
