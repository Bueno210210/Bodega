package model;

import java.time.LocalDate;
import model.enums.ETipoBebida;
import model.enums.EUnidadeMedida;

public class Bebida extends Produto {
    private String sabor;
    private boolean alcoolico;
    private ETipoBebida tipoBebida;    

    public Bebida(String descricao, double preco, String marca, LocalDate validade, short tamanho, EUnidadeMedida unidadeMedida, String sabor, boolean alcoolico, ETipoBebida tipoBebida) {
        super(descricao, preco, marca, validade, tamanho, unidadeMedida);
        
        validarBebida(sabor, alcoolico, tipoBebida);

        this.sabor = sabor;
        this.alcoolico = alcoolico;
        this.tipoBebida = tipoBebida;
    } 

    private void validarBebida(String sabor, boolean alcoolico, ETipoBebida tipoBebida)
    {
        validarSabor(sabor);
        validarTipoBebida(tipoBebida);
    }
    
    private void validarSabor(String sabor)
    {
        if(sabor == null || sabor.trim().isEmpty())
            throw new IllegalArgumentException("O sabor deve ser informado.");

        if(sabor.length() < 3)
            throw new IllegalArgumentException("O sabor deve ter pelo menos 3 caracteres.");
    }

    private void validarTipoBebida(ETipoBebida tipoBebida)
    {
        if(tipoBebida == null)
            throw new IllegalArgumentException("O tipo de bebida deve ser informado.");

        if(Enum.valueOf(ETipoBebida.class, tipoBebida.name()) == null)
            throw new IllegalArgumentException("O tipo de bebida informado é inválido.");
    }

    public String getSabor() {
        return sabor;
    }

    public void setSabor(String sabor) {
        validarSabor(sabor);
        this.sabor = sabor;
    }

    public boolean isAlcoolico() {
        return alcoolico;
    }

    public void setAlcoolico(boolean alcoolico) {
        this.alcoolico = alcoolico;
    }

    public ETipoBebida getTipoBebida() {
        return tipoBebida;
    }

    public void setTipoBebida(ETipoBebida tipoBebida) {
        validarTipoBebida(tipoBebida);
        this.tipoBebida = tipoBebida;
    }
}
