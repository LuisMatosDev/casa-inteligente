package oop.casa_inteligente.interfaces;

/**
 * Interface que define o contrato para cálculo de consumo energético.
 * @author Luis Matos
 */
public interface ConsumidorEnergia
{
    /**
     * Calcula o consumo energético do dispositivo para um período específico.
     * @param horas Número de horas de funcionamento
     * @return Consumo total em kWh
     */
    double calcularConsumo(double horas);
    
    /**
     * Obtém o consumo acumulado desde a instalação.
     * @return Consumo acumulado kWh
     */
    double getConsumoAcumulado();
    
    /**
     * Reinicia o contador do consumo acumulado.
     */
    void reiniciarConsumoAcumulado();
}
