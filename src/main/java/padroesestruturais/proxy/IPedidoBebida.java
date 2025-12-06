package padroesestruturais.proxy;

import java.util.List;

public interface IPedidoBebida {
    List<String> obterDetalhesBasicos();
    List<Float> obterPrecosEspeciais(Funcionario funcionario);
}
