package oop.casa_inteligente.enums;

/**
 * Enumeração que representa os modos de operação da casa inteligente.
 * Cada modo altera o comportamento dos dispositivos de forma específica.
 * @author Luis Matos
 */
public enum ModoCasa
{
    NORMAL("Normal"),
    FERIAS("Férias"),
    ECO("Eco"),
    NOTURNO("Noturno"),
    SEGURANCA("Segurança");
    
    private final String descricao;
    
    ModoCasa(String descricao)
    {
        this.descricao = descricao;
    }
    
    public String getDescricao()
    {
        return descricao;
    }
}
