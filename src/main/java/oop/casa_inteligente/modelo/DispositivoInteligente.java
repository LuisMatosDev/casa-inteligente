package oop.casa_inteligente.modelo;

import oop.casa_inteligente.enums.*;
import oop.casa_inteligente.interfaces.*;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Classe abstrata que representa um dispositivo inteligente genérico.
 * @author Luis Matos
 */
public abstract class DispositivoInteligente implements ControloRemoto, ConsumidorEnergia
{
    // Atributos comuns a todos os dispositivos
    private final String id;
    private String nome;
    private EstadoDispositivo estado;
    private final TipoDispositivo tipo;
    private DivisaoCasa divisao;
    private double potenciaMedia; // em watts
    private double consumoAcumulado; // em kWh
    private LocalDateTime dataInstalacao;
    private LocalDateTime ultimaAtualizacao;
    
    /**
     * Construtor protegido para ser usado pelas subclasses.
     */
    protected DispositivoInteligente(String nome, TipoDispositivo tipo,
                                     DivisaoCasa divisao, double potenciaMedia)
    {
        this.id = UUID.randomUUID().toString();
        this.nome = nome;
        this.tipo = tipo;
        this.divisao = divisao;
        this.potenciaMedia = potenciaMedia;
        this.estado = EstadoDispositivo.DESLIGADO;
        this.consumoAcumulado = 0.0;
        this.dataInstalacao = LocalDateTime.now();
        this.ultimaAtualizacao = LocalDateTime.now();
    }
    
    // Métodos abstratos a implementar pelas subclasses
    public abstract void executarAcao();
    public abstract void atualizarParametros();
    
    // Implementação dos métodos da interface ControloRemoto
    @Override
    public boolean ligarRemotamente()
    {
        if (estado == EstadoDispositivo.EM_MANUTENCAO)
        {
            throw new oop.casa_inteligente.excecoes.OperacaoInvalidaException(
            "Ligar", "Dispositivo em manutenção não pode ser ligado");
        }
        
        this.estado = EstadoDispositivo.LIGADO;
        this.ultimaAtualizacao = LocalDateTime.now();
        return true;
    }
    
    @Override
    public boolean desligarRemotamente()
    {
        this.estado = EstadoDispositivo.DESLIGADO;
        this.ultimaAtualizacao = LocalDateTime.now();
        return true;
    }
    
    @Override
    public abstract void ajustarParaModoCasa(ModoCasa modo);
    
    @Override
    public String obterEstado()
    {
        return String.format("Dispositivo: %s | Estado: %s | Divisão: %s | Consumo: %.2f kWh",
                nome, estado.getDescricao(), divisao.getNome(), consumoAcumulado);
    }
    
    // Implementação dos métodos da interface ConsumidorEnergia
    @Override
    public double calcularConsumo(double horas)
    {
        if (estado == EstadoDispositivo.DESLIGADO)
        {
            return 0.0;
        }
        
        double consumo = (potenciaMedia * horas) / 1000.0; // Converter watts para kWh
        
        // Ajustar consumo baseado no estado
        if (estado == EstadoDispositivo.EM_MODO_ECO)
        {
            consumo *= 0.7; // Reduz consumo em 30% no modo eco
        }
        
        consumoAcumulado += consumo;
        ultimaAtualizacao = LocalDateTime.now();
        
        return consumo;
    }
    
    @Override
    public double getConsumoAcumulado()
    {
        return consumoAcumulado;
    }
    
    @Override
    public void reiniciarConsumoAcumulado()
    {
        this.consumoAcumulado = 0.0;
        this.ultimaAtualizacao = LocalDateTime.now();
    }
    
    // Getters

    public String getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public EstadoDispositivo getEstado() {
        return estado;
    }

    public TipoDispositivo getTipo() {
        return tipo;
    }

    public DivisaoCasa getDivisao() {
        return divisao;
    }

    public double getPotenciaMedia() {
        return potenciaMedia;
    }

    public LocalDateTime getDataInstalacao() {
        return dataInstalacao;
    }

    public LocalDateTime getUltimaAtualizacao() {
        return ultimaAtualizacao;
    }
    
    // Setters

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setEstado(EstadoDispositivo estado) {
        this.estado = estado;
    }

    public void setDivisao(DivisaoCasa divisao) {
        this.divisao = divisao;
    }

    public void setPotenciaMedia(double potenciaMedia) {
        this.potenciaMedia = potenciaMedia;
    }

    public void setConsumoAcumulado(double consumoAcumulado) {
        this.consumoAcumulado = consumoAcumulado;
    }

    public void setDataInstalacao(LocalDateTime dataInstalacao) {
        this.dataInstalacao = dataInstalacao;
    }

    public void setUltimaAtualizacao(LocalDateTime ultimaAtualizacao) {
        this.ultimaAtualizacao = ultimaAtualizacao;
    }
    
    @Override
    public String toString()
    {
        return String.format("%s [ID: %s, Tipo: %s, Estado: %s]",
                nome, id.substring(0, 8),
                tipo.getDescricao(), estado.getDescricao());
    }
}
