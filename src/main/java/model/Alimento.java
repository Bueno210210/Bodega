package model;

import java.time.LocalDate;
import model.enums.ETipoAlimento;
import model.enums.EUnidadeMedida;

public class Alimento extends Produto{
    private ETipoAlimento tipoAlimento;

    public Alimento(String descricao, double preco, String marca, LocalDate validade, short tamanho, EUnidadeMedida unidadeMedida, ETipoAlimento tipoAlimento) {
        super(descricao, preco, marca, validade, tamanho, unidadeMedida);
        validarTipoAlimento(tipoAlimento);
        this.tipoAlimento = tipoAlimento;
    }
    
    private void validarTipoAlimento(ETipoAlimento tipoAlimento)
    {
        if(tipoAlimento == null)
            throw new IllegalArgumentException("O tipo de alimento deve ser informado.");

        if(Enum.valueOf(ETipoAlimento.class, tipoAlimento.name()) == null)
            throw new IllegalArgumentException("O tipo de alimento informado é inválido.");
    }

    public ETipoAlimento getTipoAlimento() {
        return tipoAlimento;
    }

    public void setTipoAlimento(ETipoAlimento tipoAlimento) {
        validarTipoAlimento(tipoAlimento);
        this.tipoAlimento = tipoAlimento;
    }
    
    
    
}
