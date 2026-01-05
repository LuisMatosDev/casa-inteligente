package oop.casa_inteligente.modelo.dispositivos;


import oop.casa_inteligente.modelo.DispositivoInteligente;
import oop.casa_inteligente.enums.*;


/**
 * Classe que representa um sistema de climatização.
 * @author Luis Matos
 */
public class SistemaClimatizacao extends DispositivoInteligente
{
    private double temperaturaAtual;
    private double temperaturaDesejada;
    private boolean modoAquecimento;
    private boolean modoArrefecimento;
    private double velocidadeVentilador; // 0 a 100%
    
    public SistemaClimatizacao(String nome, DivisaoCasa divisao, double temperaturaInicial)
    {
        super(nome, TipoDispositivo.CLIMATIZACAO, divisao, 1500.0); // 1500W de consumo
        this.temperaturaAtual = temperaturaInicial;
        this.temperaturaDesejada = 22.0;
        this.modoAquecimento = false;
        this.modoArrefecimento = false;
        this.velocidadeVentilador = 50.0;
    }
    
    @Override
    public void executarAcao()
    {
        // Simula o funcionamento do sistema de climatização
        if (getEstado() == EstadoDispositivo.LIGADO ||
            getEstado() == EstadoDispositivo.EM_MODO_ECO)
        {
            double diferenca = temperaturaDesejada - temperaturaAtual;
            
            if (Math.abs(diferenca) > 0.5)
            {
                if(diferenca > 0)
                {
                    modoAquecimento = true;
                    modoArrefecimento = false;
                    // Aquecer
                    temperaturaAtual += 0.5;
                }
                else
                {
                    modoAquecimento = false;
                    modoArrefecimento = true;
                    // Arrefecer
                    temperaturaAtual -= 0.5;
                }
            }
            else
            {
                // Temperatura estável
                modoAquecimento = false;
                modoArrefecimento = false;
                velocidadeVentilador = 30.0;
            }
        }
    }
    
    @Override
    public void atualizarParametros()
    {
        // Ajusta parâmetros baseados na temperatura atual
        if (modoAquecimento)
        {
            velocidadeVentilador = Math.min(100, velocidadeVentilador + 10);
        }
        else if (modoArrefecimento)
        {
            velocidadeVentilador = Math.min(100, velocidadeVentilador + 10);
        }
        else
        {
            velocidadeVentilador = Math.max(20, velocidadeVentilador - 5);
        }
    }
    
    @Override
    public double calcularConsumo(double horas)
    {
        double consumoBase = super.calcularConsumo(horas);
        
        // Ajusta consumo baseado na velocidade do ventilador
        consumoBase *= (velocidadeVentilador / 100.0);
        
        // Ajusta consumo baseado no modo de operação
        if (modoAquecimento || modoArrefecimento)
        {
            consumoBase *= 1.2; // 20% mais de consumo quando ativo
        }
        
        return consumoBase;
    }
    
    @Override
    public void ajustarParaModoCasa(ModoCasa modo)
    {
        switch (modo)
        {
            case FERIAS:
                temperaturaDesejada = 18.0; // Temperatura mais baixa
                setEstado(EstadoDispositivo.LIGADO);
                break;
            case ECO:
                temperaturaDesejada = 20.0; // Temperatura económica
                setEstado(EstadoDispositivo.EM_MODO_ECO);
                velocidadeVentilador = 40.0;
                break;
            case NOTURNO:
                temperaturaDesejada = 19.0; // Temperatura noturna
                setEstado(EstadoDispositivo.LIGADO);
                velocidadeVentilador = 30.0;
                break;
            default:
                setEstado(EstadoDispositivo.LIGADO);
        }
    }
    
    // Métodos específicos da classe
    public void definirTemperatura(double temperatura)
    {
        this.temperaturaDesejada = temperatura;
        if (temperaturaDesejada > temperaturaAtual)
        {
            modoAquecimento = true;
            modoArrefecimento = false;
        }
        else
        {
            modoAquecimento = false;
            modoArrefecimento = true;
        }
    }
    
    // Getters específicos
    public double getTemperaturaAtual()
    {
        return temperaturaAtual;
    }

    public double getTemperaturaDesejada()
    {
        return temperaturaDesejada;
    }

    public boolean isModoAquecimento()
    {
        return modoAquecimento;
    }

    public boolean isModoArrefecimento()
    {
        return modoArrefecimento;
    }

    public double getVelocidadeVentilador()
    {
        return velocidadeVentilador;
    }
    
    @Override
    public String obterEstado()
    {
        String modo = modoAquecimento ? "AQUECIMENTO" :
                      modoArrefecimento ? "ARREFECIMENTO" : "STANDBY";
        return String.format("%s | Temp: %.1fºC/%.1fºC | Modo: %s | Vent: %.0f%%",
                super.obterEstado(), temperaturaAtual, temperaturaDesejada,
                modo, velocidadeVentilador);
    }
}
