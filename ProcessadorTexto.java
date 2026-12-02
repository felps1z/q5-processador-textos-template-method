/**
 * Template Method (padrao Template Method).
 *
 * <p>Define o esqueleto invariavel do algoritmo num metodo template
 * ({@link #converterTexto(String)}), delegando o passo que varia
 * ({@link #converterCaracteres(char[])}) a subclasses. Unifica e simplifica
 * os processadores antes duplicados ({@code TudoMaiuscula}/{@code TudoMinuscula}).</p>
 */
public abstract class ProcessadorTexto {

    /**
     * Metodo template: NAO deve ser sobrescrito (final). Fixa a sequencia
     * extrair -> converter -> juntar; so o passo "converter" varia.
     */
    public final String converterTexto(String entrada) {
        char[] caracteres = extrairCaracteres(entrada);
        char[] convertidos = converterCaracteres(caracteres);
        return juntarCaracteres(convertidos);
    }

    /** Passo comum concreto: quebra a entrada em caracteres. */
    protected char[] extrairCaracteres(String texto) {
        if (texto == null) {
            return new char[0];
        }
        return texto.toCharArray();
    }

    /** Passo primitivo (hook): implementado por cada subclasse. */
    protected abstract char[] converterCaracteres(char[] chars);

    /** Passo comum concreto: remonta a String a partir dos caracteres. */
    protected String juntarCaracteres(char[] chars) {
        return new String(chars);
    }
}
