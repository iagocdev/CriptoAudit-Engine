# CriptoAudit-Engine

O **CryptoAudit-Engine** é um motor de auditoria e validação de transações de criptomoedas desenvolvido em Java puro. O projeto foi construído do zero utilizando a metodologia **TDD (Test-Driven Development)** e focado em precisão financeira, tratamento de exceções e segurança de dados.

---

##  Regras de Negócio & Escudos de Proteção

1. **Validação de Endereço de Carteira:** Impede o processamento de transações para carteiras nulas ou com extensão inferior a 10 caracteres (`IllegalArgumentException`).
2. **Filtro de Carteiras Suspeitas (Blacklist):** Identifica e isola automaticamente carteiras associadas a atividades maliciosas baseando-se em padrões e prefixos de risco (ex: `0xBAD`).
3. **Motor de Cálculo de Taxas de Auditoria:**
    * Transações até R$ 1.000,00: Cobrança de taxa fixa de **R$ 10,00**.
    * Transações acima de R$ 1.000,00: Cobrança percentual de **2% do valor total**.

---

## Conceitos & Boas Práticas Aplicadas

* **TDD (Test-Driven Development):** Desenvolvimento orientado pelo ciclo **Red ➔ Green ➔ Refactor**, garantindo alta cobertura de testes e código testável por design.
* **Math & Precision Money:** Uso do `BigDecimal` com manipulação explícita de escala (`setScale`) e arredondamento (`RoundingMode.HALF_UP`) para garantir precisão monetária sem erros de ponto flutuante.
* **Tratamento de Exceções & Guard Clauses:** Validação defensiva precoce na entrada de métodos.
* **Inspecção e Debugging:** Validação do fluxo de execução e estados da JVM com breakpoint e inspeção de memória no Debugger.

---

##  Tecnologias Utilizadas

* **Java 17+**
* **Apache Maven** (Gerenciamento de dependências e build)
* **JUnit 5** (Framework de testes unitários)
* **BigDecimal API** (Precisão cirúrgica para cálculos monetários)

---

## Estrutura do Projeto

```text
CryptoAudit-Engine/
├── pom.xml                   <-- Configuração Maven e dependências do JUnit 5
├── README.md
└── src/
    ├── main/
    │   └── java/
    │       └── service/
    │           └── AuditoriaService.java  <-- Lógica de negócio e regras do motor
    └── test/
        └── java/
            └── AuditoriaServiceTest.java <-- Suíte de testes unitários (TDD)
```
Como Executar os Testes Unitários
Para compilar o projeto e executar toda a suíte de testes automatizados via terminal:

````bash
mvn test
````
Como Clonar e Executar Localmente

````bash
git clone [https://github.com/iagocdev/CryptoAudit-Engine.git]
````
Navegue até o diretório do projeto


````bash
cd CryptoAudit-Engine
````
Execute os testes para validar o funcionamento do motor:

````bash
mvn compile test
````