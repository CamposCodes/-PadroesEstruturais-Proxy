package padroesestruturais.proxy;

import java.util.Arrays;
import java.util.List;

public class PedidoBebida implements IPedidoBebida {
    
    private Integer pedidoId;
    private String bebida;
    private String tamanho;
    private Float precoBase;
    private Float precoGerente;
    
    public PedidoBebida(int pedidoId) {
        this.pedidoId = pedidoId;
        PedidoBebida objeto = BD.getPedidoBebida(pedidoId);
        this.bebida = objeto.bebida;
        this.tamanho = objeto.tamanho;
        this.precoBase = objeto.precoBase;
        this.precoGerente = objeto.precoGerente;
    }
    
    public PedidoBebida(Integer pedidoId, String bebida, String tamanho, Float precoBase, Float precoGerente) {
        this.pedidoId = pedidoId;
        this.bebida = bebida;
        this.tamanho = tamanho;
        this.precoBase = precoBase;
        this.precoGerente = precoGerente;
    }
    
    public Integer getPedidoId() {
        return pedidoId;
    }
    
    @Override
    public List<String> obterDetalhesBasicos() {
        return Arrays.asList(this.bebida, this.tamanho);
    }
    
    @Override
    public List<Float> obterPrecosEspeciais(Funcionario funcionario) {
        return Arrays.asList(this.precoBase, this.precoGerente);
    }
}
