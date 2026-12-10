# Teste de sabotagem

Quebramos o app de propósito 5 vezes. Regra: em nenhuma ele pode fechar sozinho.

| # | O que fizemos | O que apareceu na tela | Quebrou? |
|---|---------------|------------------------|----------|
| 1 | Ligamos o modo avião e abrimos o app | Tela de Erro com "Não deu para carregar" e botão Tentar novamente | Não |
| 2 | Trocamos a URL da API por uma que não existe | Tela de Erro | Não |
| 3 | Mudamos o endpoint para `todos?_limit=0` (lista vazia) | Tela Vazio com "Nenhuma tarefa por aqui ainda." | Não |
| 4 | Colocamos um `delay(5000)` antes da chamada | Tela Carregando por 5 segundos, depois a lista | Não |
| 5 | Lançamos `throw RuntimeException("teste")` dentro do repositório | Tela de Erro; ao tirar o throw e tocar em Tentar novamente, a lista voltou | Não |

Conclusão: o try/catch no ViewModel segura todos os erros e o `when` sem `else` obriga a tela a ter os quatro casos.
