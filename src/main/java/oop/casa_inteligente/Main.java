package oop.casa_inteligente;

import oop.casa_inteligente.gestao.CasaInteligente;
import oop.casa_inteligente.gestao.Divisao;
import oop.casa_inteligente.modelo.utilizadores.Utilizador;
import oop.casa_inteligente.modelo.RegistoAcao;
import oop.casa_inteligente.modelo.dispositivos.*;
import oop.casa_inteligente.enums.*;
import oop.casa_inteligente.excecoes.*;
import java.util.List;

/**
 * Classe principal para demonstração completa do sistema de casa inteligente.
 * @author Luis Matos
 */
public class Main
{

    public static void main(String[] args)
    {
        System.out.println("=== SISTEMA DE GESTÃO DE CASA INTELIGENTE ===\n");
        
        try
        {
            // Criar casa inteligente
            System.out.println("1. Criando casa inteligente...");
            CasaInteligente minhaCasa = new CasaInteligente("Rua das Flores, 123, Braga");
            System.out.println("✓ Casa criada: " + minhaCasa.getMorada());
            
            // Registar utilizadores
            System.out.println("\n2. Registando utilizadores...");
            
            Utilizador admin = minhaCasa.registarUtilizador(
                "Administrador", "admin@casa.pt", TipoUtilizador.ADMINISTRADOR);
            Utilizador maria = minhaCasa.registarUtilizador(
                "Maria Silva", "maria@casa.pt", TipoUtilizador.MORADOR);
            Utilizador joao = minhaCasa.registarUtilizador(
                "João Santos", "joao@casa.pt", TipoUtilizador.MORADOR);
            Utilizador ana = minhaCasa.registarUtilizador(
                "Ana Costa", "ana@casa.pt", TipoUtilizador.CRIANCA);
            Utilizador convidado = minhaCasa.registarUtilizador(
                "Convidado", "convidado@casa.pt", TipoUtilizador.CONVIDADO);
            
            System.out.println("✓ Utilizadores registados: " + minhaCasa.getUtilizadores().size());
            
            // Autenticar utilizador
            System.out.println("\n3. Autenticando utilizador...");
            Utilizador utilizadorAtivo = minhaCasa.autenticarUtilizador("maria@casa.pt");
            System.out.println("✓ Utilizador autenticado: " + utilizadorAtivo.getNome());
            
            // Criar dispositivos
            System.out.println("\n4. Criando dispositivos inteligentes...");
            
            // Sensores
            SensorAmbiental sensorSala = new SensorAmbiental(
                "Sensor Principal Sala", DivisaoCasa.SALA, 21.5);
            SensorAmbiental sensorQuarto = new SensorAmbiental(
                "Sensor Quarto Principal", DivisaoCasa.QUARTO, 19.0);
            
            // Câmaras
            /* Este código encontra-se comentado pois existe um problema com o enum
             * das divisões e não permite adicionar dispositivos ao corredor sem
             * causar problemas na execução do programa.
             * CamaraVigilancia camaraEntrada = new CamaraVigilancia(
             * "Câmara Entrada", DivisaoCasa.CORREDOR_ENTRADA, 100, 45);
            */
            CamaraVigilancia camaraJardim = new CamaraVigilancia(
                "Câmara Jardim", DivisaoCasa.JARDIM, 95, 150.0);
            
            // Climatização
            SistemaClimatizacao acSala = new SistemaClimatizacao(
                "Ar Condicionado Sala", DivisaoCasa.SALA, 22.0);
            SistemaClimatizacao aquecedorQuarto = new SistemaClimatizacao(
                "Aquecedor Quarto", DivisaoCasa.QUARTO, 20.0);
            
            // Electrodomésticos
            ElectrodomesticoInteligente frigorifico = new ElectrodomesticoInteligente(
                "Frigorífico Inteligente", DivisaoCasa.COZINHA, 150.0, 350.0);
            ElectrodomesticoInteligente maquinaLavar = new ElectrodomesticoInteligente(
                "Máquina de Lavar", DivisaoCasa.CASA_DE_BANHO, 2000.0, 8.0);
            
            // Iluminação
            SistemaIluminacao luzSala = new SistemaIluminacao(
                "Iluminação Principal Sala", DivisaoCasa.SALA);
            SistemaIluminacao luzQuarto = new SistemaIluminacao(
                "Iluminação Quarto", DivisaoCasa.QUARTO);
            
            // Assistente de voz
            AssistenteVoz assistente = new AssistenteVoz(
                "Assistente Casa", DivisaoCasa.SALA, "Casa");
            
            // Adicionar dispositivos (com utilizador autenticado)
            System.out.println("\n5. Adicionando dispositivos à casa...");
            
            minhaCasa.adicionarDispositivo(sensorSala, DivisaoCasa.SALA, maria.getId());
            minhaCasa.adicionarDispositivo(sensorQuarto, DivisaoCasa.QUARTO, maria.getId());
            // Linha abaixo comentada devido a razões explicadas acima!! Não mexer!!!
            //minhaCasa.adicionarDispositivo(camaraEntrada, DivisaoCasa.CORREDOR_ENTRADA, admin.getId());
            minhaCasa.adicionarDispositivo(camaraJardim, DivisaoCasa.JARDIM, admin.getId());
            minhaCasa.adicionarDispositivo(acSala, DivisaoCasa.SALA, maria.getId());
            minhaCasa.adicionarDispositivo(aquecedorQuarto, DivisaoCasa.QUARTO, maria.getId());
            minhaCasa.adicionarDispositivo(frigorifico, DivisaoCasa.COZINHA, admin.getId());
            minhaCasa.adicionarDispositivo(maquinaLavar, DivisaoCasa.CASA_DE_BANHO, maria.getId());
            minhaCasa.adicionarDispositivo(luzSala, DivisaoCasa.SALA, maria.getId());
            minhaCasa.adicionarDispositivo(luzQuarto, DivisaoCasa.QUARTO, maria.getId());
            minhaCasa.adicionarDispositivo(assistente, DivisaoCasa.SALA, admin.getId());
            
            System.out.println("✓ Dispositivos adicionados: " + minhaCasa.getNumeroDispositivos());
            
            // Demonstrar interações de diferentes utilizadores
            System.out.println("\n6. Demonstração de interações por tipo de utilizador:");
            
            // Maria (Morador) interage com dispositivos
            System.out.println("\n--- Interações da Maria (Morador) ---");
            minhaCasa.ligarDispositivo(sensorSala.getId(), maria.getId());
            minhaCasa.ligarDispositivo(luzSala.getId(), maria.getId());
            minhaCasa.ligarDispositivo(acSala.getId(), maria.getId());
            
            // Maria inicia programa na máquina de lavar
            maquinaLavar.iniciarPrograma("Económico", 90);
            minhaCasa.ligarDispositivo(maquinaLavar.getId(), maria.getId());
            
            // João (Morador) altera modo da casa
            System.out.println("\n--- Interações do João (Morador) ---");
            minhaCasa.ativarModo(ModoCasa.ECO, joao.getId());
            
            // Ana (Criança) tenta ligar dispositivo (deve falhar por permissão)
            System.out.println("\n--- Tentativa da Ana (Criança) ---");
            try
            {
                minhaCasa.ligarDispositivo(aquecedorQuarto.getId(), ana.getId());
            } 
            catch (PermissaoNegadaException e)
            {
                System.out.println("✗ Permissão negada (esperado): " + e.getMessage());
            }
            
            // Convidado tem acesso limitado
            System.out.println("\n--- Interações do Convidado ---");
            try
            {
                minhaCasa.ligarDispositivo(luzSala.getId(), convidado.getId());
                System.out.println("✓ Convidado pode ligar luz da sala");
            }
            catch (PermissaoNegadaException e)
            {
                System.out.println("✗ " + e.getMessage());
            }
            
            // Simular funcionamento
             System.out.println("\n7. Simulando funcionamento da casa...");
            
            // Simular 24 horas (8h modo ECO, 8h modo NORMAL, 8h modo NOCTURNO)
            minhaCasa.ativarModo(ModoCasa.ECO, admin.getId());
            minhaCasa.simularFuncionamento(8, admin.getId());
            
            minhaCasa.ativarModo(ModoCasa.NORMAL, admin.getId());
            minhaCasa.simularFuncionamento(8, admin.getId());
            
            minhaCasa.ativarModo(ModoCasa.NOTURNO, admin.getId());
            minhaCasa.simularFuncionamento(8, admin.getId());
        
            // Calcular consumo
            System.out.println("\n8. Cálculo de consumo energético...");
            double consumoTotal = minhaCasa.calcularConsumoTotal();
            System.out.printf("✓ Consumo total após 24 horas: %.3f kWh%n", consumoTotal);
            
            // Análise por divisão
            System.out.println("\n--- Consumo por divisão ---");
            for (Divisao divisao : minhaCasa.getDivisoes())
            {
                double consumoDivisao = divisao.getConsumoAcumulado();
                if (consumoDivisao > 0)
                {
                    System.out.printf("  %s: %.3f kWh%n", 
                        divisao.getTipoDivisao().getNome(), consumoDivisao);
                }
            }
            
            // Apresentar estatísticas
            System.out.println("\n9. Estatísticas do sistema:");
            System.out.println(minhaCasa.obterEstatisticasUtilizadores());
            
            // Histórico de ações
            System.out.println("\n10. Últimas ações no sistema:");
            List<RegistoAcao> ultimasAcoes = minhaCasa.obterUltimasAcoesGlobais(10);
            for (RegistoAcao acao : ultimasAcoes)
            {
                System.out.println("  " + acao.obterResumo());
            }
            
            // Histórico da Maria
            System.out.println("\n11. Histórico de ações da Maria:");
            List<RegistoAcao> historicoMaria = minhaCasa.obterHistoricoUtilizador(maria.getId());
            int limite = Math.min(5, historicoMaria.size());
            for (int i = 0; i < limite; i++)
            {
                System.out.println("  " + historicoMaria.get(i).obterResumo());
            }
            
            // Detalhes completos
            System.out.println("\n12. Detalhes completos da casa:");
            System.out.println(minhaCasa.obterDetalhesDispositivos());
            
            // Demonstrar funcionalidades específicas dos dispositivos
            System.out.println("\n13. Funcionalidades específicas dos dispositivos:");
            
            // Assistente de voz
            System.out.println("\n--- Assistente de Voz ---");
            assistente.ativarEscuta();
            assistente.executarRotina("acordar");
            assistente.executarRotina("cinema");
            
            // Sistema de iluminação
            System.out.println("\n--- Sistema de Iluminação ---");
            luzSala.definirCena("leitura");
            System.out.println("  Luz da sala ajustada para modo leitura");
            
            luzQuarto.definirCena("relaxamento");
            System.out.println("  Luz do quarto ajustada para modo relaxamento");
            
            // Eletrodoméstico inteligente
            System.out.println("\n--- Eletrodoméstico Inteligente ---");
            System.out.println("  Programas disponíveis na máquina de lavar:");
            for (String programa : maquinaLavar.getProgramasDisponiveis())
            {
                System.out.println("    • " + programa);
            }
            
            // Terminar sessão
            System.out.println("\n14. Terminando sessão...");
            minhaCasa.terminarSessao();
            System.out.println("✓ Sessão terminada");
            
            // Resumo final
            System.out.println("\n" + "=".repeat(50));
            System.out.println("RESUMO FINAL DO SISTEMA:");
            System.out.println("=".repeat(50));
            System.out.println("• Casa: " + minhaCasa.getMorada());
            System.out.println("• Utilizadores registados: " + minhaCasa.getUtilizadores().size());
            System.out.println("• Dispositivos instalados: " + minhaCasa.getNumeroDispositivos());
            System.out.println("• Divisões geridas: " + minhaCasa.getDivisoes().size());
            System.out.println("• Ações registadas: " + minhaCasa.getRegistosGlobais().size());
            System.out.printf("• Consumo total: %.3f kWh%n", minhaCasa.getConsumoTotalAcumulado());
            System.out.println("=".repeat(50));
            
        }
        catch (Exception e)
        {
            System.err.println("\n✗ ERRO NO SISTEMA: " + e.getMessage());
            e.printStackTrace();
            
            // Demonstração de tratamento de exceções
            try
            {
                System.out.println("\nTentando recuperar do erro...");
                
                // Tentar criar uma casa simples para demonstração
                CasaInteligente casaSimples = new CasaInteligente("Casa de Recuperação");
                System.out.println("✓ Casa de recuperação criada com sucesso");
                
            }
            catch (Exception ex)
            {
                System.err.println("✗ Não foi possível recuperar do erro: " + ex.getMessage());
            }
        }
        finally
        {
            System.out.println("\n" + "=".repeat(50));
            System.out.println("EXECUÇÃO DO PROGRAMA TERMINADA");
            System.out.println("=".repeat(50));            
        }
    }
}
