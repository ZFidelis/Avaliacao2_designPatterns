O padrão **Strategy** foi escolhido porque permite alterar dinamicamente o comportamento de um objeto em tempo de execução, trocando o algoritmo utilizado sem modificar o código cliente.

**Implementação**
A classe comum **ContextoFinanceiro** recebe todos os valores concretos (capital, volatilidade e taxa de juros) e permite a utilização atráves dos demais métodos

E a interface **IRiscoStrategy** responsável pela "conexão" entre os métodos de cálculos desejados, que permite o dinamismo entre os algoritmos de risco 