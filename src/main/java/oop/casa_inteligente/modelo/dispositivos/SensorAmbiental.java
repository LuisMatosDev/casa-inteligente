package oop.casa_inteligente.modelo.dispositivos;


import oop.casa_inteligente.modelo.DispositivoInteligente;
import oop.casa_inteligente.enums.*;


/**
 * Classe que representa um sensor ambiental.
 * @author Luis Matos
 */
public class SensorAmbiental extends DispositivoInteligente
{
    private double temperatura;
    private double humidade;
    private double qualidadeAr;
    private boolean detecaoMovimento;
    private final double temperaturaIdeal;
    
    public SensorAmbiental(String nome, DivisaoCasa divisao, double temperaturaIdeal)
    {
        super(nome, TipoDispositivo.SENSOR_AMBIENTAL, divisao, 5.0); // 5W de consumo
        this.temperatura = 20.0;
        this.humidade = 50.0;
        this.qualidadeAr = 90.0;
        this.detecaoMovimento = false;
        this.temperaturaIdeal = temperaturaIdeal;
    }
    
    @Override
    public void executarAcao()
    {
        // Simula leituras do sensor
        temperatura += (Math.random() - 0.5) * 2;
        humidade += (Math.random() - 0.5) * 5;
        qualidadeAr += (Math.random() - 0.5) * 3;
        
        // Limitar valores
        temperatura = Math.max(10, Math.min(40, temperatura));
        humidade = Math.max(20, Math.min(90, humidade));
        qualidadeAr = Math.max(50, Math.min(100, qualidadeAr));
        
        // Deteção de movimento aleatória (30% de chance)
        detecaoMovimento = Math.random() > 0.7;
    }
    
    @Override
    public void atualizarParametros()
    {
        // Atualiza parâmetros específicos do sensor
        executarAcao();
    }
    
    @Override
    public void ajustarParaModoCasa(ModoCasa modo)
    {
        switch (modo)
        {
            case FERIAS:
                // Em modo férias, aumenta a sensibilidade de deteção de movimento
                setEstado(EstadoDispositivo.EM_ALERTA);
                break;
            case ECO:
                // Modo Eco - reduz frequência de leituras (não implementado aqui)
                setEstado(EstadoDispositivo.EM_MODO_ECO);
                break;
            case NOTURNO:
                // Modo noturno - aumenta sensibilidade
                setEstado(EstadoDispositivo.LIGADO);
                break;
            default:
                setEstado(EstadoDispositivo.LIGADO);
        }
    }
    
    // Getters específicos
    public double getTemperatura()
    {
        return temperatura;
    }

    public double getHumidade()
    {
        return humidade;
    }

    public double getQualidadeAr()
    {
        return qualidadeAr;
    }

    public boolean isDetecaoMovimento()
    {
        return detecaoMovimento;
    }

    public double getTemperaturaIdeal()
    {
        return temperaturaIdeal;
    }
    
    @Override
    public String obterEstado()
    {
        return String.format("%s | Temp: %.1fºC | Hum: %.1f%% | QA: %.1f%% | Mov: %s",
                super.obterEstado(), temperatura, humidade, qualidadeAr,
                detecaoMovimento ? "Sim" : "Não");
    }
}
