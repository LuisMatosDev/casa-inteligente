package oop.casa_inteligente.enums;

/**
 * Enumeração que representa os estados possíveis de um dispositivo.
 * @author Luis Matos
 */
public enum EstadoDispositivo
{
    LIGADO("Ligado"),
    DESLIGADO("Desligado"),
    EM_MODO_ECO("Modo Eco"),
    EM_ALERTA("Em Alerta"),
    EM_MANUTENCAO("Em Manutenção");
    
    private final String descricao;
    
    EstadoDispositivo(String descricao)
    {
        this.descricao = descricao;
    }
    
    public String getDescricao()
    {
        return descricao;
    }
}
