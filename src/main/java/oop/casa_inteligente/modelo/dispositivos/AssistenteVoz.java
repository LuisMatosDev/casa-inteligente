package oop.casa_inteligente.modelo.dispositivos;

import oop.casa_inteligente.modelo.DispositivoInteligente;
import oop.casa_inteligente.enums.*;
import java.time.LocalDateTime;
import java.util.*;

/**
 * Classe que representa um assistente de voz.
 * Controla os outros dispositivos através de comandos de voz.
 * @author Luis Matos
 */
public class AssistenteVoz extends DispositivoInteligente
{
    private String idioma;
    private boolean escutaAtiva;
    private List<String> historicoComandos;
    private Map<String, String> rotinasVoz;
    private boolean reconhecimentoVoz;
    private boolean sinteseVoz;
    private String nomeAssistente;
    
    public AssistenteVoz(String nome, DivisaoCasa divisao, String nomeAssistente)
    {
        super(nome, TipoDispositivo.ELECTRODOMESTICO, divisao, 15.0);
        this.nomeAssistente = nomeAssistente;
        this.idioma = "pt-PT";
        this.escutaAtiva = false;
        this.historicoComandos = new ArrayList<>();
        this.rotinasVoz = new HashMap<>();
        this.reconhecimentoVoz = true;
        this.sinteseVoz = true;
        
        inicializarRotinasPadrao();
    }
    
    /**
     * Inicializa rotinas de voz padrão.
     */
    private void inicializarRotinasPadrao()
    {
        rotinasVoz.put("acordar", "Ligar iluminação, aumentar temperatura, reproduzir notícias");
        rotinasVoz.put("sair", "Desligar dispositivos não essenciais, ativar modo segurança");
        rotinasVoz.put("dormir", "Desligar iluminação, baixar temperatura, ativar modo noturno");
        rotinasVoz.put("cinema", "Escurecer iluminação, ligar TV, desligar notificações");
        rotinasVoz.put("limpeza", "Iniciar aspirador, abrir janelas, aumentar ventilação");
    }
    
    @Override
    public void executarAcao()
    {
        // Simula processamento de comandos
        if (escutaAtiva && getEstado() == EstadoDispositivo.LIGADO)
        {
            // Em sistema real, processaria áudio aqui
            processarComandoSimulado();
        }
    }
    
    @Override
    public void atualizarParametros()
    {
        // Mantém parâmetros atualizados
        if (getEstado() == EstadoDispositivo.DESLIGADO)
        {
            escutaAtiva = false;
        }
    }
    
    /**
     * Processa um comando de voz simulado (para demonstração).
     */
    private void processarComandoSimulado()
    {
        // Em sistema real, isto seria substituído por processamento de áudio
        // Para demonstração, simula comandos aleatórios
        if (Math.random() < 0.1) // 10% de chance de comando por ciclo
        {
            String[] comandos =
            {
                "liga a luz",
                "desliga a televisão",
                "qual é a temperatura",
                "ajusta para 22 graus",
                "que horas são",
                "adiciona leite à lista de compras"
            };
            
            String comando = comandos[(int)(Math.random() * comandos.length)];
            historicoComandos.add(comando);
            
            // Limita histórico a 100 comandos
            if (historicoComandos.size() > 100)
            {
                historicoComandos.remove(0);
            }
        }
    }
    
    @Override
    public void ajustarParaModoCasa(ModoCasa modo)
    {
        switch (modo)
        {
            case FERIAS:
                setEstado(EstadoDispositivo.LIGADO);
                escutaAtiva = true;
                // Em férias, responde apenas a comandos de segurança
                break;
            case ECO:
                setEstado(EstadoDispositivo.EM_MODO_ECO);
                escutaAtiva = true;
                // Modo eco - respostas mais curtas, menos processamento
                break;
            case NOTURNO:
                setEstado(EstadoDispositivo.LIGADO);
                escutaAtiva = true;
                // Modo noturno - volume reduzido, luz indicadora desligada
                break;
            case SEGURANCA:
                setEstado(EstadoDispositivo.LIGADO);
                escutaAtiva = true;
                // Modo segurança - alertas sonoros ativos
                break;
            default:
                setEstado(EstadoDispositivo.LIGADO);
                escutaAtiva = true;
        }
    }
    
    /**
     * Ativa a escuta do assistente.
     */
    public void ativarEscuta()
    {
        if (getEstado() != EstadoDispositivo.LIGADO)
        {
            ligarRemotamente();
        }
        escutaAtiva = true;
        System.out.println(nomeAssistente + ": Estou a ouvir...");
    }
    
    /**
     * Desativa a escuta do assistente.
     */
    public void desativarEscuta()
    {
        escutaAtiva = false;
        System.out.println(nomeAssistente + ": Escuta desativada.");
    }
    
    /**
     * Executa uma rotina pré-definida.
     * @param nomeRotina Nome da rotina a executar
     */
    public void executarRotina(String nomeRotina)
    {
        if (rotinasVoz.containsKey(nomeRotina.toLowerCase()))
        {
            String acoes = rotinasVoz.get(nomeRotina.toLowerCase());
            System.out.println(nomeAssistente + ": Executando rotina '" + nomeRotina + "' - " + acoes);
        
            // Em sistema real, isto acionaria outros dispositivos
            registarComando("executar_rotina", nomeRotina);
        }
        else
        {
            System.out.println(nomeAssistente + ": Rotina '" + nomeRotina + "' não encontrada.");
        }
    }
    
    /**
     * Adiciona um comando ao histórico.
     */
    private void registarComando(String tipo, String comando)
    {
        String registro = LocalDateTime.now().format(
                java.time.format.DateTimeFormatter.ofPattern("HH:mm:ss")) + 
                " - " + tipo + ": " + comando;
        historicoComandos.add(registro);
    }
    
    /**
     * Define uma nova rotina de voz.
     */
    public void definirRotina(String nome, String acoes)
    {
        rotinasVoz.put(nome.toLowerCase(), acoes);
        System.out.println(nomeAssistente + ": Rotina '" + nome + "' definida.");
    }
    
    // Getters e setters específicos
    public String getIdioma()
    {
        return idioma;
    }

    public void setIdioma(String idioma)
    {
        this.idioma = idioma;
    }

    public boolean isEscutaAtiva()
    {
        return escutaAtiva;
    }

    public List<String> getHistoricoComandos()
    {
        return new ArrayList<>(historicoComandos);
    }

    public Map<String, String> getRotinasVoz()
    {
        return new HashMap<>(rotinasVoz);
    }

    public boolean isReconhecimentoVoz()
    {
        return reconhecimentoVoz;
    }

    public void setReconhecimentoVoz(boolean reconhecimentoVoz)
    {
        this.reconhecimentoVoz = reconhecimentoVoz;
    }

    public boolean isSinteseVoz()
    {
        return sinteseVoz;
    }

    public void setSinteseVoz(boolean sinteseVoz)
    {
        this.sinteseVoz = sinteseVoz;
    }

    public String getNomeAssistente()
    {
        return nomeAssistente;
    }

    public void setNomeAssistente(String nomeAssistente)
    {
        this.nomeAssistente = nomeAssistente;
    }
    
    @Override
    public String obterEstado()
    {
        String estadoEscuta = escutaAtiva ? "A ouvir" : "Em espera";
        return String.format("%s | Assistente: %s | Idioma: %s | Estado: %s%n " + 
                           " Comandos registados: %d | Rotinas: %d",
        super.obterEstado(), nomeAssistente, idioma, estadoEscuta,
        historicoComandos.size(), rotinasVoz.size());
    }
}
