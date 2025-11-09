O padrão **State** foi escolhido porque permite que um objeto altere seu comportamento de acordo com o estado atual, sem a necessidade de múltiplos condicionais ou verificações complexas.

**Implementação**
A classe **UsinaContexto** representa o contexto principal, mantendo o estado atual e as variáveis de operação

As classes concretas de **Estado**, implementam a interface comum **EstadoUsina** que define o comportamento de cada estado e suas respectivas transições. De forma que cada estado é responsável por suas próprias regras de transição,