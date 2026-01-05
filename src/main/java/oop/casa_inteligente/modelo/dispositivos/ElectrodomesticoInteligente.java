package oop.casa_inteligente.modelo.dispositivos;

import oop.casa_inteligente.modelo.DispositivoInteligente;
import oop.casa_inteligente.enums.*;
import java.time.LocalDateTime;
import java.util.*;

/**
 * Classe que representa um electrodoméstico inteligente.
 * Exemplos: máquina de lavar, forno, frigorífico, máquina de café.
 * @author Luis Matos
 */
public class ElectrodomesticoInteligente extends DispositivoInteligente
{
    private String programaAtual;
    private int tempoRestante; // em minutos
    private double capacidade; // em litros ou quilogramas
    private boolean notificacoesAtivas;
    private int nivelEficiencia; // 1-5 estrelas
    private LocalDateTime fimPrograma;
    private Map<String, Double> programas; // Nome do programa > consumo
    
    public ElectrodomesticoInteligente(String nome, DivisaoCasa divisao,
                                       double potenciaMedia, double capacidade)
    {
        super(nome, TipoDispositivo.ELECTRODOMESTICO, divisao, potenciaMedia);
        this.capacidade = capacidade;
        this.programaAtual = "Desligado";
        this.tempoRestante = 0;
        this.notificacoesAtivas = true;
        this.nivelEficiencia = 3;
        this.fimPrograma = null;
        this.programas = inicializarPrograma();
    }
    
    /**
     *  Inicializa os programas disponíveis para o electrodoméstico.
     */
    private Map<String, Double> inicializarPrograma()
    {
        Map<String, Double> programas = new HashMap<>();
        programas.put("Rápido", 0.8);
        programas.put("Normal", 1.0);
        programas.put("Económico", 0.6);
        programas.put("Intensivo", 1.5);
        programas.put("Delicado", 0.7);
        programas.put("Auto", 1.2);
        return programas;
    }
    
    @Override
    public void executarAcao()
    {
        if (getEstado() == EstadoDispositivo.LIGADO && tempoRestante > 0)
        {
            // Reduz tempo restante
            tempoRestante--;
            
            // Se o tempo acabou, finaliza o programa
            if (tempoRestante <= 0)
            {
                finalizarPrograma();
            }
        }
    }
    
    @Override
    public void atualizarParametros()
    {
        // Atualiza parâmetros baseados no programa atual
        if (tempoRestante > 0 && fimPrograma == null)
        {
            fimPrograma = LocalDateTime.now().plusMinutes(tempoRestante);
        }
        
        // Verifica se o programa acabou
        if (fimPrograma != null && LocalDateTime.now().isAfter(fimPrograma))
        {
            finalizarPrograma();
        }
    }
    
    /**
     *  Finaliza o programa em execução.
     */
    private void finalizarPrograma()
    {
        tempoRestante = 0;
        programaAtual = "Desligado";
        fimPrograma = null;
        
        if (notificacoesAtivas)
        {
            System.out.println(getNome() + ": Programa terminado.");
        }
    }
    
    /**
     * Inicia um programa no electrodoméstico.
     * @param programa Nome do programa a iniciar
     * @param duracaoMinutos Duração do programa em minutos
     */
    public void iniciarPrograma(String programa, int duracaoMinutos)
    {
        if (!programas.containsKey(programa))
        {
            throw new IllegalArgumentException("Programa não disponível: " + programa);
        }
        
        if (getEstado() == EstadoDispositivo.DESLIGADO)
        {
            ligarRemotamente();
        }
        
        this.programaAtual = programa;
        this.tempoRestante = duracaoMinutos;
        this.fimPrograma = LocalDateTime.now().plusMinutes(duracaoMinutos);
        
        System.out.println(getNome() + ": Programa '" + programa + "' iniciado. " +
                "Duração: " + duracaoMinutos + " minutos.");
    }
    
    @Override
    public void ajustarParaModoCasa(ModoCasa modo)
    {
        switch (modo)
        {
            case FERIAS:
                // Em férias, desliga electrodomésticos não essenciais
                if (!getNome().toLowerCase().contains("frigorífico") && 
                    !getNome().toLowerCase().contains("congelador"))
                {
                    setEstado(EstadoDispositivo.DESLIGADO);
                    cancelarPrograma();
                }
                break;
            case ECO:
                setEstado(EstadoDispositivo.EM_MODO_ECO);
                notificacoesAtivas = false;
                // Reduz automaticamente para programa económico se estiver em execução
                if (tempoRestante > 0 && !programaAtual.equals("Económico"))
                {
                    iniciarPrograma("Económico", tempoRestante);
                }
                break;
            case NOTURNO:
                // No noturno, apenas mantém ligados os essenciais
                if (getNome().toLowerCase().contains("frigorífico") ||
                    getNome().toLowerCase().contains("congelador") ||
                    tempoRestante > 0)
                {
                    setEstado(EstadoDispositivo.LIGADO);
                }
                else
                {
                    setEstado(EstadoDispositivo.DESLIGADO);
                }
                break;
            case SEGURANCA:
                // Modo segurança - mantém funcionamento normal
                setEstado(EstadoDispositivo.LIGADO);
                break;
            default:
                // Modo normal
                setEstado(EstadoDispositivo.LIGADO);
        }
    }
    
    @Override
    public double calcularConsumo(double horas)
    {
        double consumoBase = super.calcularConsumo(horas);
        
        // Ajusta consumo baseado no programa atual
        if (programas.containsKey(programaAtual))
        {
            consumoBase *= programas.get(programaAtual);
        }
        
        // Ajusta consumo baseado na eficiência
        double fatorEficiencia = 1.0 - ((nivelEficiencia - 1) * 0.1);
        consumoBase *= fatorEficiencia;
        
        return consumoBase;
    }
    
    /**
     * Cancela o programa em execução.
     */
    public void cancelarPrograma()
    {
        programaAtual = "Desligado";
        tempoRestante = 0;
        fimPrograma = null;
    }
    
    /**
     * Obtém os programas disponíveis.
     * @return Lista de nomes dos programas
     */
    public List<String> getProgramasDisponiveis()
    {
        return new ArrayList<>(programas.keySet());
    }
    
    // Getters e setters específicos
    public String getProgramaAtual()
    {
        return programaAtual;
    }

    public int getTempoRestante()
    {
        return tempoRestante;
    }

    public double getCapacidade()
    {
        return capacidade;
    }

    public boolean isNotificacoesAtivas()
    {
        return notificacoesAtivas;
    }

    public void setNotificacoesAtivas(boolean notificacoesAtivas)
    {
        this.notificacoesAtivas = notificacoesAtivas;
    }
    
    public int getNivelEficiencia()
    {
        return nivelEficiencia;
    }

    public void setNivelEficiencia(int nivelEficiencia)
    {
        this.nivelEficiencia = nivelEficiencia;
    }

    public LocalDateTime getFimPrograma()
    {
        return fimPrograma;
    }

    @Override
    public String obterEstado()
    {
        String tempoFormatado = tempoRestante > 0 ?
           String.format("%d min restantes", tempoRestante) : "Inativo";
        
        return String.format("%s | Programa: %s | %s | Eficiência: %d/5 | Capacidade: %.1f",
                super.obterEstado(), programaAtual, tempoFormatado,
                nivelEficiencia, capacidade);
    }
}
