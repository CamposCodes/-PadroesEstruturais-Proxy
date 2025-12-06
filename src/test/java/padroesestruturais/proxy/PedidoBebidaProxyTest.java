package padroesestruturais.proxy;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class PedidoBebidaProxyTest {
    
    @BeforeEach
    void setUp() {
        BD.addPedidoBebida(new PedidoBebida(1, "Café Espresso", "P", 5.50f, 4.50f));
        BD.addPedidoBebida(new PedidoBebida(2, "Cappuccino", "G", 12.00f, 9.50f));
    }
    
    @Test
    void deveRetornarDetalhesBasicosPedido() {
        PedidoBebidaProxy pedido = new PedidoBebidaProxy(1);
        
        assertEquals(Arrays.asList("Café Espresso", "P"), pedido.obterDetalhesBasicos());
    }
    
    @Test
    void deveRetornarPrecosEspeciaisParaGerente() {
        Funcionario gerente = new Funcionario("Carlos", true);
        PedidoBebidaProxy pedido = new PedidoBebidaProxy(2);
        
        assertEquals(Arrays.asList(12.00f, 9.50f), pedido.obterPrecosEspeciais(gerente));
    }
    
    @Test
    void deveRetornarExcecaoUsuarioNaoAutorizadoConsultarPrecosEspeciais() {
        try {
            Funcionario barista = new Funcionario("Paula", false);
            PedidoBebidaProxy pedido = new PedidoBebidaProxy(2);
            
            pedido.obterPrecosEspeciais(barista);
            fail();
        }
        catch (IllegalArgumentException e) {
            assertEquals("Funcionário não autorizado a visualizar preços especiais", e.getMessage());
        }
    }
}
