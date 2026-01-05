package oop.casa_inteligente.modelo.dispositivos;

import oop.casa_inteligente.modelo.DispositivoInteligente;
import oop.casa_inteligente.enums.*;
import java.time.LocalTime;
import java.util.*;

/**
 *
 * @author Luis Matos
 */
public class SistemaIluminacao extends DispositivoInteligente
{
    private int intensidade; // 0-100%
    private int temperaturaCor; // 1000K-10000K
    private String corRGB; // formato "R,G,B"
    private boolean modoAutomatico;
    private boolean sensorPresenca;
    private boolean sensorLuminosidade;
    private int horarioInicioNoturno;
    private int horarioFimNoturno;
    
    public SistemaIluminacao(String nome, DivisaoCasa divisao)
    {
        super(nome, TipoDispositivo.ILUMINACAO, divisao, 60.0); // 60W equivalente LED
        this.intensidade = 70;
        this.temperaturaCor = 4000; // Neutra (4000K)
        this.corRGB = "255, 255, 255"; // Branco
        this.modoAutomatico = true;
        this.sensorPresenca = true;
        this.sensorLuminosidade = true;
        this.horarioInicioNoturno = 22; // 22:00
        this.horarioFimNoturno = 6; // 06:00
    }
    
    @Override
    public void executarAcao()
    {
        if (modoAutomatico && getEstado() == EstadoDispositivo.LIGADO)
        {
            ajustarAutomaticamente();
        }
        
        // Simula deteção de presença (em sistema real, integraria com sensor)
        if (sensorPresenca)
        {
            simularDetecaoPresenca();
        }
    }
    
    @Override
    public void atualizarParametros()
    {
        // Atualiza parâmetros baseados em condições externas simuladas
        if (sensorLuminosidade)
        {
            ajustarBaseadoLuminosidade();
        }
    }
    
    /**
     *  Ajusta automaticamente a iluminação baseado na hora do dia.
     */
    private void ajustarAutomaticamente()
    {
        LocalTime agora = LocalTime.now();
        int hora = agora.getHour();
        
        if (hora >= horarioInicioNoturno || hora < horarioFimNoturno)
        {
            // Modo noturno - luz mais quente e menos intensa
            intensidade = 40;
            temperaturaCor = 2700;
            corRGB = "255, 240, 220"; // Branco quente
        }
        else if (hora >= 18 && hora < horarioInicioNoturno)
        {
            // Entardecer - transição para noturno
            intensidade = 60;
            temperaturaCor = 3000;
            corRGB = "255, 250, 240"; // Branco neutro quente
        }
        else if (hora >= 12 && hora < 18)
        {
            // Tarde - luz neutra
            intensidade = 80;
            temperaturaCor = 4000;
            corRGB = "255, 255, 255"; // Branco neutro
        }
        else
        {
            // Manhã - luz fria para despertar
            intensidade = 90;
            temperaturaCor = 5000;
            corRGB = "255, 255, 250"; // Branco frio
        }
    }
    
    /**
     * Simula deteção de presença (para demonstração)
     */
    private void simularDetecaoPresenca()
    {
        // Num sistema real, isto seria controlador por um sensor
        // Para demonstração, usa-se probabilidade baseada na hora
        LocalTime agora = LocalTime.now();
        int hora = agora.getHour();
        
        double probabilidadePresenca;
        if (hora >= 7 && hora <= 9)
        {
            probabilidadePresenca = 0.8; // Manhã
        }
        else if (hora >= 18 && hora <= 22)
        {
            probabilidadePresenca = 0.9; // Noite
        }
        else if (hora >= 23 || hora <= 6)
        {
            probabilidadePresenca = 0.1; // Madrugada
        }
        else
        {
            probabilidadePresenca = 0.5; // Resto do dia
        }
        
        // Se não detetar presença durante "30 minutos", desliga
        if (Math.random() > probabilidadePresenca)
        {
            // Simulação: 10% de chance de desligar por falta de presença
            if (Math.random() < 0.1 && getEstado() == EstadoDispositivo.LIGADO)
            {
                setEstado(EstadoDispositivo.DESLIGADO);
            }
        }
    }
    
    /**
     * Ajusta baseado em luminosidade simulada.
     */
    private void ajustarBaseadoLuminosidade()
    {
        // Simula condições climáticas
        boolean sol = Math.random() > 0.3; // 70% de chance de sol
        boolean nublado = Math.random() > 0.5; // 50% de chance de sol
        
        if (sol && !nublado)
        {
            // Sol - reduz intensidade
            intensidade = Math.max(30, intensidade - 20);
        }
        else if (!sol && nublado)
        {
            // Nublado - aumenta intensidade
            intensidade = Math.min(100, intensidade + 20);
        }
    }
    
    @Override
    public void ajustarParaModoCasa(ModoCasa modo)
    {
        switch (modo)
        {
            case FERIAS:
                // Em férias, liga aleatoriamente para simular presença
                modoAutomatico = true;
                sensorPresenca = false; //  Desativa sensor para não desligar
                if (Math.random() > 0.7)
                {
                    setEstado(EstadoDispositivo.LIGADO);
                    intensidade = 50;
                    temperaturaCor = 3000;
                }
                else
                {
                    setEstado(EstadoDispositivo.DESLIGADO);
                }
                break;
            case ECO:
                setEstado(EstadoDispositivo.EM_MODO_ECO);
                intensidade = 50;
                modoAutomatico = true;
                sensorPresenca = true;
                break;
            case NOTURNO:
                setEstado(EstadoDispositivo.LIGADO);
                intensidade = 30;
                temperaturaCor = 2200; // Luz muito quente e suave
                corRGB = "255, 220 , 180";
                modoAutomatico = false;
                sensorPresenca = true;
                break;
            case SEGURANCA:
                // Modo segurança: máxima iluminação
                setEstado(EstadoDispositivo.LIGADO);
                intensidade = 100;
                temperaturaCor = 6000; // Luz fria e brilhante
                corRGB = "255, 255, 255";
                modoAutomatico = false;
                sensorPresenca = false;
                break;
            default:
                setEstado(EstadoDispositivo.LIGADO);
                modoAutomatico = true;
                sensorPresenca = true;
        }
    }
    
    /**
     * Ajusta manualmente a iluminação.
     */
    public void ajustarLuz(int intensidade, int temperaturaCor, String corRGB)
    {
        this.intensidade = Math.max(0, Math.min(100, intensidade));
        this.temperaturaCor = Math.max(0, Math.min(10000, temperaturaCor));
        this.corRGB = corRGB;
        this.modoAutomatico = false;
    }
    
    /**
     * Define cena pré-configurada.
     */
    public void definirCena(String cena)
    {
        switch (cena.toLowerCase())
        {
            case "leitura":
                ajustarLuz(80, 4000, "255, 255, 240");
                break;
            case "cinema":
                ajustarLuz(20, 2700, "255, 200, 150");
                break;
            case "concentracao":
                ajustarLuz(90, 5000, "255, 255, 255");
                break;
            case "relaxamento":
                ajustarLuz(40, 3000, "255, 230, 200");
                break;
            case "festa":
                modoAutomatico = false;
                // Ciclo de cores (simplificado)
                String[] cores = {"255, 0, 0", "0, 255, 0", "0, 0, 255", "255, 255, 0",
                    "255, 0, 255", "0, 255, 255"};
                corRGB = cores[(int)(Math.random() * cores.length)];
                intensidade = 100;
                break;
        }
    }
    
    @Override
    public double calcularConsumo(double horas)
    {
        double consumoBase = super.calcularConsumo(horas);
        
        // Ajusta consumo baseado na intensidade (linear)
        double consumoAjustado = consumoBase * (intensidade / 100.0);
        
        return consumoAjustado;
    }
    
    // Getters e Setters específicos
    public int getIntensidade()
    {
        return intensidade;
    }

    public int getTemperaturaCor()
    {
        return temperaturaCor;
    }

    public String getCorRGB()
    {
        return corRGB;
    }

    public boolean isModoAutomatico()
    {
        return modoAutomatico;
    }

    public void setModoAutomatico(boolean modoAutomatico)
    {
        this.modoAutomatico = modoAutomatico;
    }

    public boolean isSensorPresenca()
    {
        return sensorPresenca;
    }

    public void setSensorPresenca(boolean sensorPresenca)
    {
        this.sensorPresenca = sensorPresenca;
    }

    public boolean isSensorLuminosidade()
    {
        return sensorLuminosidade;
    }

    public void setSensorLuminosidade(boolean sensorLuminosidade)
    {
        this.sensorLuminosidade = sensorLuminosidade;
    }

    public int getHorarioInicioNoturno()
    {
        return horarioInicioNoturno;
    }

    public void setHorarioInicioNoturno(int horario)
    {
        this.horarioInicioNoturno = Math.max(0, Math.min(23, horario));
    }

    public int getHorarioFimNoturno()
    {
        return horarioFimNoturno;
    }

    public void setHorarioFimNoturno(int horario)
    {
        this.horarioFimNoturno = Math.max(0, Math.min(23, horario));
    }
    
    @Override
    public String obterEstado()
    {
        String modo = modoAutomatico ? "Automático" : "Manual";
        String sensorP = sensorPresenca ? "Ativo" : "Inativo";
        String sensorL = sensorLuminosidade ? "Ativo" : "Inativo";
        
        return String.format("%s | Intensidade: %d%% | Cor: %dK | RGB: %s | Modo: %s%n" + 
                " Sensor Presença: %s | Sensor Luminosidade: %s",
                super.obterEstado(), intensidade, temperaturaCor, corRGB, modo,
                sensorP, sensorL);
    }
    
}
