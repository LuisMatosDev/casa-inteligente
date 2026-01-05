package oop.casa_inteligente.testes;

import oop.casa_inteligente.gestao.CasaInteligente;
import oop.casa_inteligente.modelo.utilizadores.Utilizador;
import oop.casa_inteligente.modelo.dispositivos.*;
import oop.casa_inteligente.enums.*;
import oop.casa_inteligente.excecoes.*;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;


/**
 * Classe de testes unitários para o sistema de casa inteligente.
 * Demonstra testes de diferentes componentes do sistema.
 * @author Luis Matos
 */
class TestesCasaInteligente {
    
    private CasaInteligente casa;
    private Utilizador administrador;
    private Utilizador morador;
    
    @BeforeEach
    void setUp() throws Exception {
        // Configuração inicial para cada teste
        casa = new CasaInteligente("Rua de Teste, 123");
        
        // Registrar utilizadores de teste
        administrador = casa.registarUtilizador(
            "Admin Teste", "admin@teste.pt", TipoUtilizador.ADMINISTRADOR);
        morador = casa.registarUtilizador(
            "Morador Teste", "morador@teste.pt", TipoUtilizador.MORADOR);
    }
    
    @Test
    void testCriacaoCasa() {
        assertNotNull(casa);
        assertEquals("Rua de Teste, 123", casa.getMorada());
        assertEquals(ModoCasa.NORMAL, casa.getModoAtual());
    }
    
    @Test
    void testRegistoUtilizadores() {
        assertEquals(3, casa.getUtilizadores().size()); // Admin padrão + 2 de teste
    }
    
    @Test
    void testRegistoUtilizadorEmailDuplicado() {
        assertThrows(IllegalArgumentException.class, () -> {
            casa.registarUtilizador("Outro", "admin@teste.pt", TipoUtilizador.MORADOR);
        });
    }
    
    @Test
    void testAutenticacaoUtilizador() throws UtilizadorNaoEncontradoException {
        Utilizador autenticado = casa.autenticarUtilizador("morador@teste.pt");
        assertNotNull(autenticado);
        assertEquals("Morador Teste", autenticado.getNome());
        assertEquals(casa.getUtilizadorAtual(), autenticado);
    }
    
    @Test
    void testAutenticacaoUtilizadorInexistente() {
        assertThrows(UtilizadorNaoEncontradoException.class, () -> {
            casa.autenticarUtilizador("inexistente@teste.pt");
        });
    }
    
    @Test
    void testAdicionarDispositivoComPermissao() throws Exception {
        // Autenticar administrador
        casa.autenticarUtilizador("admin@teste.pt");
        
        // Criar e adicionar dispositivo
        SensorAmbiental sensor = new SensorAmbiental(
            "Sensor Teste", DivisaoCasa.SALA, 22.0);
        
        casa.adicionarDispositivo(sensor, DivisaoCasa.SALA, administrador.getId());
        
        assertEquals(1, casa.getNumeroDispositivos());
    }
    
    @Test
    void testAdicionarDispositivoSemPermissao() throws Exception {
        // Autenticar criança (sem permissão)
        Utilizador crianca = casa.registarUtilizador(
            "Criança Teste", "crianca@teste.pt", TipoUtilizador.CRIANCA);
        casa.autenticarUtilizador("crianca@teste.pt");
        
        SensorAmbiental sensor = new SensorAmbiental(
            "Sensor Teste", DivisaoCasa.SALA, 22.0);
        
        assertThrows(PermissaoNegadaException.class, () -> {
            casa.adicionarDispositivo(sensor, DivisaoCasa.SALA, crianca.getId());
        });
    }
    
    @Test
    void testLigarDispositivo() throws Exception {
        casa.autenticarUtilizador("admin@teste.pt");
        
        SensorAmbiental sensor = new SensorAmbiental(
            "Sensor Teste", DivisaoCasa.SALA, 22.0);
        casa.adicionarDispositivo(sensor, DivisaoCasa.SALA, administrador.getId());
        
        // Ligar dispositivo
        casa.ligarDispositivo(sensor.getId(), administrador.getId());
        
        assertEquals(EstadoDispositivo.LIGADO, sensor.getEstado());
    }
    
    @Test
    void testAtivarModoCasa() throws Exception {
        casa.autenticarUtilizador("admin@teste.pt");
        
        // Ativar modo ECO
        casa.ativarModo(ModoCasa.ECO, administrador.getId());
        
        assertEquals(ModoCasa.ECO, casa.getModoAtual());
    }
    
    @Test
    void testSimularFuncionamento() throws Exception {
        casa.autenticarUtilizador("admin@teste.pt");
        
        // Adicionar alguns dispositivos
        SensorAmbiental sensor = new SensorAmbiental(
            "Sensor Teste", DivisaoCasa.SALA, 22.0);
        SistemaIluminacao luz = new SistemaIluminacao(
            "Luz Teste", DivisaoCasa.SALA);
        
        casa.adicionarDispositivo(sensor, DivisaoCasa.SALA, administrador.getId());
        casa.adicionarDispositivo(luz, DivisaoCasa.SALA, administrador.getId());
        
        // Simular 10 horas
        casa.simularFuncionamento(10, administrador.getId());
        
        // Verificar que o consumo foi calculado
        assertTrue(casa.calcularConsumoTotal() > 0);
    }
    
    @Test
    void testRemoverUtilizador() throws Exception {
        // Tentar remover administrador (único)
        assertThrows(IllegalStateException.class, () -> {
            casa.removerUtilizador(administrador.getId());
        });
    }
    
    @Test
    void testHistoricoAcoes() throws Exception {
        casa.autenticarUtilizador("admin@teste.pt");
        
        // Realizar algumas ações
        casa.ativarModo(ModoCasa.ECO, administrador.getId());
        
        // Verificar histórico
        assertFalse(casa.obterUltimasAcoesGlobais(5).isEmpty());
    }
    
    @Test
    void testEstatisticasUtilizadores() {
        String estatisticas = casa.obterEstatisticasUtilizadores();
        assertNotNull(estatisticas);
        assertTrue(estatisticas.contains("Estatísticas"));
    }
    
    @Test
    void testDetalhesDispositivos() throws Exception {
        casa.autenticarUtilizador("admin@teste.pt");
        
        // Adicionar dispositivo
        SensorAmbiental sensor = new SensorAmbiental(
            "Sensor Teste", DivisaoCasa.SALA, 22.0);
        casa.adicionarDispositivo(sensor, DivisaoCasa.SALA, administrador.getId());
        
        String detalhes = casa.obterDetalhesDispositivos();
        assertNotNull(detalhes);
        assertTrue(detalhes.contains("Sensor Teste"));
    }
    
    @Test
    void testTerminarSessao() throws Exception {
        casa.autenticarUtilizador("morador@teste.pt");
        assertNotNull(casa.getUtilizadorAtual());
        
        casa.terminarSessao();
        assertNull(casa.getUtilizadorAtual());
    }
    
    @AfterEach
    void tearDown() {
        // Limpeza após cada teste
        casa = null;
        administrador = null;
        morador = null;
    }
}


