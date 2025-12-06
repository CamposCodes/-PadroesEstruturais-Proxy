# Proxy — Sistema de Controle de Acesso a Pedidos de Bebidas

<p align="center">
	<a href="https://www.ufjf.br/" rel="noopener">
		<img width=261 height=148 src="https://upload.wikimedia.org/wikipedia/commons/thumb/7/71/Logo_da_UFJF.png/640px-Logo_da_UFJF.png" alt="Logo UFJF">
	</a>
</p>

<h3 align="center">DCC078-2025.3-A — Aspectos Avançados em Engenharia de Software (UFJF/ICE)</h3>

---

## 📝 Sumário
- [Sobre](#sobre)
- [Diagrama de Classe](#diagrama)
- [Funcionalidades](#funcionalidades)
- [Tecnologias](#tecnologias)
- [Exemplo de Uso](#exemplo)
- [Como Executar e Testes](#testes)
- [Autor](#autor)

## 🧐 Sobre <a name="sobre"></a>
> **Disciplina:** DCC078 – Aspectos Avançados em Engenharia de Software   </br>
> **Projeto:** Demonstração do padrão Proxy em um sistema de controle de acesso a pedidos de bebidas   </br>
> **Docente:** Prof. Marco Antônio Pereira Araújo  </br>
> **Data de entrega:** 06/12/2025   </br>
> **Aluno:** [Gabriel Campos Lima Alves](#autor)  </br>

### Padrão Proxy
Implementação do padrão **Proxy** aplicada a um sistema de controle de acesso a dados de pedidos de bebidas em um estabelecimento. O foco é fornecer um intermediário que controla o acesso ao objeto real, implementando validações de segurança e lazy loading. Demonstra:
- Controle de acesso baseado em permissões de usuário
- Validação de autorização antes de acessar dados sensíveis
- Criação sob demanda do objeto real (lazy loading)
- Implementação da mesma interface do objeto real
- Separação clara entre proxy (PedidoBebidaProxy) e objeto real (PedidoBebida)
- Proteção de dados sensíveis (preços especiais) através de validação
- Facilita auditoria e logging de acessos

Também há uma interface web de demonstração interativa incluída: [Interface de Demonstração](http://localhost:8000/index.html)
<p align="center">
	<img src="./screenshot.png" alt="Captura da interface - Demonstração Proxy" width="900" />
</p>

## 📐 Diagrama de Classe <a name="diagrama"></a>
O diagrama abaixo representa a arquitetura do projeto, enfatizando o padrão **Proxy** como mecanismo de controle de acesso:

<p align="center">
	<img src="./Proxy.png" alt="Diagrama de Classe - Proxy" width="800"/>
</p>

## 🚀 Funcionalidades <a name="funcionalidades"></a>
### Sistema de Controle de Acesso a Pedidos de Bebidas
- **PedidoBebida**: Classe que representa um pedido de bebida com dados sensíveis (Objeto Real)
- **IPedidoBebida**: Interface que define o contrato para acesso aos dados (Subject)
- **PedidoBebidaProxy**: Intermediário que controla acesso e valida permissões (Proxy)
- **Funcionario**: Entidade que representa usuários com diferentes níveis de acesso

### Características do Sistema
- Objeto real criado sob demanda (lazy loading)
- Acesso público a dados básicos (bebida, tamanho)
- Acesso restrito a dados sensíveis (preços especiais) apenas para gerentes
- Validação de autorização antes de operações sensíveis
- Encapsulamento completo do objeto real

### Recursos
- ✅ Implementação completa do padrão Proxy
- ✅ Lazy loading do objeto PedidoBebida através do Proxy
- ✅ Interface `IPedidoBebida` para contrato uniforme de acesso
- ✅ Validação de autorização (isGerente) para dados sensíveis
- ✅ Métodos de acesso controlado
  - obterDetalhesBasicos() - Acessível a todos
  - obterPrecosEspeciais(Funcionario) - Apenas gerentes
- ✅ Tratamento de exceções para acesso não autorizado
- ✅ Código desacoplado e seguro
- ✅ Cobertura completa de testes com JUnit 5
- ✅ Interface web interativa para demonstração

## 🛠️ Tecnologias <a name="tecnologias"></a>
- **Java 11+**
- **JUnit 5** - Framework de testes
- **Maven** - Gerenciamento de dependências
- **HTML5/CSS3/JavaScript** - Interface web de demonstração
- **Git** - Controle de versão

## 📊 Exemplo de Uso <a name="exemplo"></a>
```java
// Criar um funcionário gerente
Funcionario gerente = new Funcionario("João", true);  // true = é gerente

// Criar acesso ao pedido através do proxy
IPedidoBebida pedido = new PedidoBebidaProxy(101);

// Acessar dados básicos (permitido para todos)
List<String> detalhes = pedido.obterDetalhesBasicos();
System.out.println("Bebida: " + detalhes.get(0));
System.out.println("Tamanho: " + detalhes.get(1));

// Acessar preços especiais (apenas gerentes)
List<Float> precos = pedido.obterPrecosEspeciais(gerente);
System.out.println("Preço Base: R$ " + precos.get(0));
System.out.println("Preço Gerente: R$ " + precos.get(1));

// Tentar acessar com funcionário comum (vai gerar exceção)
Funcionario funcionario = new Funcionario("Maria", false);  // false = não é gerente
try {
    pedido.obterPrecosEspeciais(funcionario);  // Vai lançar IllegalArgumentException
} catch (IllegalArgumentException e) {
    System.out.println("Erro: " + e.getMessage());
}
```

**Saída esperada:**
```
Bebida: Café Expresso
Tamanho: Grande
Preço Base: R$ 8.5
Preço Gerente: R$ 5.5
Erro: Funcionário não autorizado a visualizar preços especiais
```

## 🧪 Como Executar e Testes <a name="testes"></a>
### Pré-requisitos
- Java 11 ou superior
- Maven 3.6+
- Python 3 (para servidor web local - opcional)

### Comandos
```bash
# Compilar o projeto
mvn clean compile

# Executar todos os testes
mvn test

# Executar teste específico (exemplo)
mvn test -Dtest=padroesestruturais.proxy.PedidoBebidaProxyTest

# Empacotar
mvn package

# Executar servidor web para interface (em outro terminal)
python3 -m http.server 8000
```

### Testes Inclusos
- **PedidoBebidaProxyTest**: Testes unitários cobrindo:
  - Acesso a detalhes básicos por qualquer funcionário
  - Acesso a preços especiais apenas por gerentes
  - Validação de exceção para funcionários não autorizados
  - Lazy loading do objeto real na primeira chamada
  - Reutilização do objeto real em chamadas subsequentes

Total: 3 testes unitários com cobertura completa do padrão Proxy

## 👨‍💻 Autor <a name="autor"></a>
**Gabriel Campos Lima Alves**
Matrícula: 202176005
Email: campos.gabriel@estudante.ufjf.br
GitHub: [@CamposCodes](https://github.com/CamposCodes)

---

*Projeto de uso acadêmico exclusivo para a disciplina DCC078 - UFJF*
