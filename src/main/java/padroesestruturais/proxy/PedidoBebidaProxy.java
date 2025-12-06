package padroesestruturais.proxy;

import java.util.List;

public class PedidoBebidaProxy implements IPedidoBebida {
    
    private PedidoBebida pedidoBebida;
    private Integer pedidoId;
    
    public PedidoBebidaProxy(Integer pedidoId) {
        this.pedidoId = pedidoId;
    }
    
    @Override
    public List<String> obterDetalhesBasicos() {
        if (this.pedidoBebida == null) {
            this.pedidoBebida = new PedidoBebida(this.pedidoId);
        }
        return this.pedidoBebida.obterDetalhesBasicos();
    }
    
    @Override
    public List<Float> obterPrecosEspeciais(Funcionario funcionario) {
        if (!funcionario.isGerente()) {
            throw new IllegalArgumentException("Funcionário não autorizado a visualizar preços especiais");
        }
        if (this.pedidoBebida == null) {
            this.pedidoBebida = new PedidoBebida(this.pedidoId);
        }
        return this.pedidoBebida.obterPrecosEspeciais(funcionario);
    }
}
