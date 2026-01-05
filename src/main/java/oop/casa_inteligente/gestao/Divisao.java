package oop.casa_inteligente.gestao;

import oop.casa_inteligente.enums.DivisaoCasa;
import oop.casa_inteligente.excecoes.DispositivoNaoEncontradoException;
import oop.casa_inteligente.modelo.DispositivoInteligente;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Classe que representa uma divisão da casa.
 * @author Luis Matos
 */
public class Divisao
{
    private final DivisaoCasa tipoDivisao;
    private final List<DispositivoInteligente> dispositivos;
    private double area; // em metros quadrados
    
    public Divisao(DivisaoCasa tipoDivisao, double area)
    {
        this.tipoDivisao = tipoDivisao;
        this.area = area;
        this.dispositivos = new ArrayList<>();
    }
    
    /**
     * Adiciona um dispositivo à divisão.
     * @param dispositivo Dispositivo a adicionar
     */
    public void adicionarDispositivo(DispositivoInteligente dispositivo)
    {
        dispositivos.add(dispositivo);
        dispositivo.setDivisao(tipoDivisao);
    }
    
    /**
     * Remove um dispositivo da divisão.
     * @param dispositivo Dispositivo a remover
     * @return true se o dispositivo foi removido
     */
    public boolean removerDispositivo(DispositivoInteligente dispositivo)
    {
        return dispositivos.remove(dispositivo);
    }
    
    /**
     * Remove um dispositivo pelo ID.
     * @param idDispositivo ID do dispositivo a remover
     * @return Dispositivo removido
     * @throws DispositivoNaoEncontradoException Se o dispositivo não for encontrado
     */
    public DispositivoInteligente removerDispositivo(String idDispositivo)
            throws DispositivoNaoEncontradoException
    {
        for (DispositivoInteligente dispositivo : dispositivos)
        {
            if (dispositivo.getId().equals(idDispositivo))
            {
                dispositivos.remove(dispositivo);
                return dispositivo;
            }
        }
        
        throw new DispositivoNaoEncontradoException(idDispositivo);
    }
    
    /**
     * Procura dispositivos por tipo.
     * @param tipo Tipo de dispositivo a procurar
     * @return Lista de dispositivos encontrados
     */
    public List<DispositivoInteligente> procurarPorTipo(
            oop.casa_inteligente.enums.TipoDispositivo tipo)
    {
        return dispositivos.stream()
                .filter(d -> d.getTipo() == tipo)
                .collect(Collectors.toList());
    }
    
    /**
     * Calcula o consumo total da divisão.
     * @param horas Número de horas em funcionamento
     * @return Consumo total em kWh
     */
    public double calcularConsumoTotal(double horas)
    {
        return dispositivos.stream()
                .mapToDouble(d -> d.calcularConsumo(horas))
                .sum();
    }
    
    /**
     * Obtém consumo acumulado da divisão.
     * @return Consumo acumulado em kWh
     */
    public double getConsumoAcumulado()
    {
        return dispositivos.stream()
                .mapToDouble(DispositivoInteligente::getConsumoAcumulado)
                .sum();
    }
    
    
    // Getters e Setters~
    public DivisaoCasa getTipoDivisao()
    {
        return tipoDivisao;
    }

    public List<DispositivoInteligente> getDispositivos()
    {
        return new ArrayList<>(dispositivos);
    }

    public double getArea()
    {
        return area;
    }

    public void setArea(double area)
    {
        this.area = area;
    }
    
    @Override
    public String toString()
    {
        return String.format("%s (%.1f m²) - %d dispositivos",
                tipoDivisao.getNome(), area, dispositivos.size());
    }
}
