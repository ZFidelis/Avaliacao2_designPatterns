O padrão **Chain of Responsibility** foi escolhido porque permite o encadeamento de múltiplos validadores de forma sequencial e flexível, onde cada etapa decide se a próxima será executada ou interrompida.

**Implementação**
Cada **Validador** estende a classe base **ValidadorNFe**, responsável por controlar a sequência e o tratamento de falhas.

O mecanismo de *"circuit breaker"* interrompe a execução após três falhas consecutivas, e o *rollback* é aplicado em validadores que modificam dados (como o de banco de dados).
Com isso, a validação é processada de forma ordenada, segura e facilmente extensível