package oop.casa_inteligente.modelo.dispositivos;


import oop.casa_inteligente.modelo.DispositivoInteligente;
import oop.casa_inteligente.enums.*;

        
/**
 * Classe que representa uma câmara de vigilância.
 * @author Luis Matos
 */
public class CamaraVigilancia extends DispositivoInteligente
{
    private boolean gravando;
    public boolean infraVermelhosAtivos;
    public boolean detecaoMovimento;
    private int qualidadeImagem; // 1-100
    private double anguloVisão; // em graus
    
    public CamaraVigilancia(String nome, DivisaoCasa divisao)
    {
        this(nome, divisao, 70, 90.0);
    }
    
    public CamaraVigilancia(String nome, DivisaoCasa divisao,
                            int qualidadeImagem, double anguloVisao)
    {
        super(nome, TipoDispositivo.CAMARA_VIGILANCIA, divisao, 30.0); // 30W de consumo
        this.gravando = false;
        this.infraVermelhosAtivos = false;
        this.detecaoMovimento = false;
        this.qualidadeImagem = Math.max(1, Math.min(100, qualidadeImagem));
        this.anguloVisão = Math.max(30, Math.min(180, anguloVisao));
    }
    
    @Override
    public void executarAcao()
    {
        // Simula funcionamento da câmara
        if (getEstado() == EstadoDispositivo.LIGADO)
        {
            gravando = true;
            
            // 20% de chance de detetar movimento
            detecaoMovimento = Math.random() > 0.8;
            
            // Ativar infravermelhos durante a noite (simulado)
            infraVermelhosAtivos = Math.random() > 0.5;
        }
        else
        {
            gravando = false;
            detecaoMovimento = false;
            infraVermelhosAtivos = false;
        }
    }
    
    @Override
    public void atualizarParametros()
    {
        // Mantém parâmetros atualizados
        executarAcao();
    }
    
    public void ajustarQualidade(int qualidade)
    {
        this.qualidadeImagem = Math.max(1, Math.min(100, qualidade));
    }
    
    public void ajustarQualidade(int qualidade, double anguloVisao)
    {
        ajustarQualidade(qualidade);
        this.anguloVisão = Math.max(30, Math.min(180, anguloVisao));
    }
    
    @Override
    public void ajustarParaModoCasa(ModoCasa modo)
    {
        switch (modo)
        {
            case FERIAS:
            case SEGURANCA:
                // Modos de segurança - máxima vigilância
                setEstado(EstadoDispositivo.LIGADO);
                gravando = true;
                infraVermelhosAtivos = true;
                qualidadeImagem = 100;
                break;
            case ECO:
                // Modo Eco - reduz qualidade de imagem para poupar energia
                setEstado(EstadoDispositivo.EM_MODO_ECO);
                gravando = true;
                infraVermelhosAtivos = false;
                qualidadeImagem = 50;
                break;
            case NOTURNO:
                // Modo noturno - ativa infravermelhos
                setEstado(EstadoDispositivo.LIGADO);
                gravando = true;
                infraVermelhosAtivos = true;
                qualidadeImagem = 80;
                break;
            default:
                setEstado(EstadoDispositivo.LIGADO);
                gravando = true;
        }
    }
    
    @Override
    public double calcularConsumo(double horas)
    {
        double consumoBase = super.calcularConsumo(horas);
        
        // Ajusta consumo baseado na qualidade de imagem e infravermelhos
        double multiplicador = 1.0;
        
        if(infraVermelhosAtivos)
        {
            multiplicador *= 1.3; // 30% mais consumo com infravermelhos
        }
        
        multiplicador *= (qualidadeImagem / 100.0);
        
        return consumoBase * multiplicador;
    }
    
    // Getters específicos
    public boolean isGravando()
    {
        return gravando;
    }

    public boolean isInfraVermelhosAtivos()
    {
        return infraVermelhosAtivos;
    }

    public boolean isDetecaoMovimento()
    {
        return detecaoMovimento;
    }

    public int getQualidadeImagem()
    {
        return qualidadeImagem;
    }

    public double getAnguloVisão()
    {
        return anguloVisão;
    }
    
    @Override
    public String obterEstado()
    {
        return String.format("%s | Gravando: %s | IR: %s | Mov: %s | Qual: %d%%",
                super.obterEstado(), gravando ? "Sim" : "Não",
                infraVermelhosAtivos ? "Ativo" : "Inativo",
                detecaoMovimento ? "Sim" : "Não", qualidadeImagem);
    }
}
