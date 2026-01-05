package oop.casa_inteligente.enums;

/**
 * Enumeração que representa os diferentes tipos de dispositivos inteligentes.
 * Cada tipo tem características e comportamentos específicos.
 * @author Luis Matos
 */
public enum TipoDispositivo
{
    SENSOR_AMBIENTAL("Sensor Ambiental"),
    CAMARA_VIGILANCIA("Camâra de Vigilância"),
    ELECTRODOMESTICO("Electrodoméstico Inteligente"),
    CLIMATIZACAO("Sistema de Climatização"),
    ILUMINACAO("Iluminação Adaptativa");
    
    private final String descricao;
    
    TipoDispositivo(String descricao)
    {
        this.descricao = descricao;
    }
    
    public String getDescricao()
    {
        return descricao;
    }
}
