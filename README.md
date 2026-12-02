# Q5 - Processador de Textos: padrao Template Method

Dois processadores de texto originalmente duplicados:

- `TudoMaiuscula`: converte todos os caracteres em **maiusculo**;
- `TudoMinuscula`: converte todos os caracteres em **minusculo**.

Ambos tinham o mesmo esqueleto (`extrair -> converter -> juntar`) com metodos
intencionalmente deixados em branco.

## Solucao

Padrao **Template Method**: classe abstrata `ProcessadorTexto` com metodo
template `final converterTexto(String)` fixando o esqueleto; passo comum
concreto `extrairCaracteres`, passo comum concreto `juntarCaracteres`, e hook
abstrato `converterCaracteres(char[])` implementado por subclasse. Unifica e
simplifica; **todos os metodos antes em branco foram implementados**.

As subclasses `TudoMaiuscula`/`TudoMinuscula` implementam so `converterCaracteres`.
Compatibilidade preservada com `converterTextoEmMaiusculo` /
`converterTextoEmMinusculo`.

### Mapeamento dos metodos originalmente em branco

| Original (em branco)                              | Agora                                            |
|---------------------------------------------------|--------------------------------------------------|
| `extrairCaracteres(String)`                       | `ProcessadorTexto.extrairCaracteres` (concreto)  |
| `converterCaracteresEmMaiusculo(char[])`          | `TudoMaiuscula.converterCaracteres`              |
| `converterCaracteresEmMinusculo(char[])`          | `TudoMinuscula.converterCaracteres`              |
| `juntarCaractaresAgoraMaiusculo(char[])`          | `ProcessadorTexto.juntarCaracteres` (concreto)   |
| `juntarCaractaresAgoraMinusculo(char[])`          | `ProcessadorTexto.juntarCaracteres` (concreto)   |

## Arquivos

- `ProcessadorTexto.java`, `TudoMaiuscula.java`, `TudoMinuscula.java`,
  `ProcessadorTextoDemo.java`.

## Como compilar e executar

```sh
mkdir -p out
javac -d out ProcessadorTexto.java TudoMaiuscula.java TudoMinuscula.java ProcessadorTextoDemo.java
java -cp out ProcessadorTextoDemo
```

## Uso de IA

Ver `AI_USAGE.md` e o historico de commits.
