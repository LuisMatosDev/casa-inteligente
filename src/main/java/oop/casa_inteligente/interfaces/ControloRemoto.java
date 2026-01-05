package oop.casa_inteligente.interfaces;

import oop.casa_inteligente.enums.ModoCasa;

/**
 * Interface que define o contrato para dispositivos controláveis remotamente.
 * @author Luis Matos
 */
public interface ControloRemoto
{
    /**
     * Liga o dispositivo remotamente.
     * @return true se o dispositivo foi ligado com sucesso
     */
    boolean ligarRemotamente();
    
    /**
     * Desliga o dispositivo remotamente.
     * @return true se o dispositivo foi desligado com sucesso
     */
    boolean desligarRemotamente();
    
    /**
     * Ajusta o dispositivo de acordo com o modo da casa.
     * @param modo O modo da casa a ser aplicado
     */
    void ajustarParaModoCasa(ModoCasa modo);
    
    /**
     * Obtém o estado atual do dispositivo.
     * @return String com o estado do dispositivo
     */
    String obterEstado();
}
