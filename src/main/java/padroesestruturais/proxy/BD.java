package padroesestruturais.proxy;

import java.util.HashMap;
import java.util.Map;

public class BD {
    private static Map<Integer, PedidoBebida> pedidosBebida = new HashMap<>();
    
    public static PedidoBebida getPedidoBebida(Integer pedidoId) {
        return pedidosBebida.get(pedidoId);
    }
    
    public static void addPedidoBebida(PedidoBebida pedidoBebida) {
        pedidosBebida.put(pedidoBebida.getPedidoId(), pedidoBebida);
    }
}
