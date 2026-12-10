package model;

import model.enums.EUf;

public class Endereco {
    private int id;
    private String cep;
    private String rua;
    private String bairro;
    private String numero;
    private String cidade;
    private EUf uf;
    private String complemento; 

    public Endereco(String cep,
                    String rua,
                    String bairro,
                    String numero,
                    String cidade,
                    EUf uf,
                    String complemento)
    {
        validarEndereco(cep, rua, bairro, numero, cidade, uf, complemento);
        
        this.cep = cep;
        this.rua = rua;
        this.bairro = bairro;
        this.numero = numero;
        this.cidade = cidade;
        this.uf = uf;
        this.complemento = complemento;
    }
    
    private void validarEndereco(
                    String cep,
                    String rua,
                    String bairro,
                    String numero,
                    String cidade,
                    EUf uf,
                    String complemento)
    {
        validarCep(cep);
        validarNumero(numero);
        validarUf(uf);
        validarRua(rua);
        validarBairro(bairro);
        validarCidade(cidade);
    }

    private void validarCidade(String cidade)
    {
        if(cidade == null)
            throw new IllegalArgumentException("A cidade nao pode ser nula");
        
        if(cidade.isEmpty())
            throw new IllegalArgumentException("A cidade deve ser informada");
        
        if(cidade.isBlank())
            throw new IllegalArgumentException("A cidade nao pode estar em branco");
    }

    private void validarBairro(String bairro)
    {
        if(bairro == null)
            throw new IllegalArgumentException("O bairro nao pode ser nulo");
        
        if(bairro.isEmpty())
            throw new IllegalArgumentException("O bairro deve ser informado");
        
        if(bairro.isBlank())
            throw new IllegalArgumentException("O bairro nao pode estar em branco");
    }

    private void validarRua(String rua)
    {
        if(rua == null)
            throw new IllegalArgumentException("A rua nao pode ser nula");
        
        if(rua.isEmpty())
            throw new IllegalArgumentException("A rua deve ser informada");
        
        if(rua.isBlank())
            throw new IllegalArgumentException("A rua nao pode estar em branco");
    }
    
    private void validarUf(EUf uf)
    {
        if(uf == null)
            throw new IllegalArgumentException("UF Invalida");

        if(uf.toString().isEmpty())
            throw new IllegalArgumentException("UF Invalida");

    }
    
    private void validarNumero(String numero)
    {
        if(numero == null)
            throw new IllegalArgumentException("O numero nao pode ser nulo");
        
        if(numero.isEmpty())
            throw new IllegalArgumentException("O numero deve ser informado");
        
        if(numero.isBlank())
            throw new IllegalArgumentException("O numero nao pode estar em branco");
        
        if(numero.length() > 6)
            throw new IllegalArgumentException("O numero nao pode conter mais de 6 caracteres");
        
        for(char caractere : numero.toCharArray())        
            if(!Character.isDigit(caractere))            
                throw new IllegalArgumentException("O número precisa ser NUMÉRICO");          
    }    
    
    private void validarCep(String cep)
    {
        if(cep == null)
            throw new IllegalArgumentException("O cep nao pode ser nulo");
        
        if(cep.isEmpty())
            throw new IllegalArgumentException("O cep deve ser informado");
        
        if(cep.isBlank())
            throw new IllegalArgumentException("O cep nao pode estar em branco");
        
        if(cep.length() != 8)
            throw new IllegalArgumentException("O cep deve ter 8 caracteres");
        
        for (char caractere : cep.toCharArray()) {
            if(!Character.isDigit(caractere))
            {
                throw new IllegalArgumentException("O cep deve ser numerico");
            }
        }
    }

      public String getCep() {
        return cep;
    }

    public void setCep(String cep) {
        validarCep(cep);
        this.cep = cep;
    }

    public String getRua() {
        return rua;
    }

    public void setRua(String rua) {
        validarRua(rua);
        this.rua = rua;
    }

    public String getBairro() {
        return bairro;
    }

    public void setBairro(String bairro) {
        validarBairro(bairro);
        this.bairro = bairro;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        validarNumero(numero);
        this.numero = numero;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        validarCidade(cidade);
        this.cidade = cidade;
    }

    public EUf getUf() {
        return uf;
    }

    public void setUf(EUf uf) {
        validarUf(uf);
        this.uf = uf;
    }

    public String getComplemento() {
        return complemento;
    }

    public void setComplemento(String complemento) {
        this.complemento = complemento;
    }
    
    public void setId(int id)
    {
        this.id = id;
    }
    
    public int getId()
    {
        return id;
    }
    
}
