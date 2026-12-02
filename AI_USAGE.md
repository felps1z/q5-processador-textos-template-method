# Uso de IA - Q5 (Processador de Textos / Template Method)

## Prompts utilizados

1. Prompt do usuario (original, em portugues):
   > "leia todas as instrucoes e faca apenas as tres ultimas questoes." + anexo
   > `Lista Avaliativa II.pdf` (questao **Processador de Textos**).
2. Instrucao da lista: usar auxilio de IA pedindo **passo-a-passo**, documentar
   prompts e ajustes atraves de **commits** curtos que contam a historia.
3. Requisitos tecnicos extraidos da questao:
   - padrao **Template Method**; unificar e simplificar `TudoMaiuscula` +
     `TudoMinuscula`;
   - **implementar os metodos intencionalmente deixados em branco**
     (`extrairCaracteres`, `converterCaracteresEmMaiusculo/Minusculo`,
     `juntarCaractaresAgoraMaiusculo/Minusculo`);
   - demonstrar o funcionamento; artefatos minimos.

## Passo-a-passo gerado (e commits correspondentes)

1. Extrair esqueleto comum numa classe abstrata `ProcessadorTexto`.
2. Metodo template `final converterTexto(String)`: extrair -> converter -> juntar.
3. Tornar concretos os passos comuns `extrairCaracteres` (`toCharArray`) e
   `juntarCaracteres` (`new String(chars)`); tambem implementar (nao mais
   `null`) os hooks antes em branco.
4. Declarar `converterCaracteres(char[])` abstrato; implementar
   `Character.toUpperCase` em `TudoMaiuscula`, `Character.toLowerCase` em
   `TudoMinuscula`.
   -> commits `feat: classe abstrata...` + `feat: subclasses...`.
5. Preservar API original `converterTextoEmMaiusculo/Minusculo` delegando ao
   template.
6. Criar `ProcessadorTextoDemo` com `main()`.
   -> commit `test: ...`.
7. Compilar e executar; verificar saida.
8. Documentar uso de IA.
   -> commit `docs: ...`.

## O que a IA fez que nao serviu totalmente / ajustes aplicados

- **Hooks em branco**: o codigo original devolvia `null` em
  `extrairCaracteres`, `converterCaracteres*`, `juntarCaractares*`; ajuste:
  implementar todos (`toCharArray`, `Character.toUpperCase/LowerCase`,
  `new String(chars)`).
- **Duplicacao**: dois esqueletos identicos; ajuste: mover para superclasse
  com Template Method; so `converterCaracteres` fica abstrato.
- **Nomes divergentes** (`converterTextoEmMaiusculo` vs `...Minusculo`;
  `juntarCaractaresAgoraMaiusculo` vs `...Minusculo`, com erros de digitacao):
  unificar template `converterTexto` + `juntarCaracteres`, e manter aliases
  `converterTextoEmMaiusculo/Minusculo` para compatibilidade.
- **`final` no template**: impedir subclasses de quebrar o esqueleto invariante.
- **Null-safety**: `extrairCaracteres(null)` -> vetor vazio.
- **Unicode**: conversao por `char` (`Character.toUpperCase/LowerCase`) em vez
  de `String.toUpperCase()` no todo, mantendo o fluxo de `char[]` da questao.
  (Caracteres fora do BMP nao sao tratados como um unico code point; mesma
  limitacao do codigo original baseado em `char[]`.)

## Ajustes humanos sobre a saida da IA

Solucao produzida com auxilio de IA e verificada por execucao real
(`javac` + `java`). Nenhum ajuste adicional pendente.
