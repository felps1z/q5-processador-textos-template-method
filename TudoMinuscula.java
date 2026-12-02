/** Converte todos os caracteres do texto em minusculo. */
public class TudoMinuscula extends ProcessadorTexto {

    @Override
    protected char[] converterCaracteres(char[] chars) {
        char[] resultado = new char[chars.length];
        for (int i = 0; i < chars.length; i++) {
            resultado[i] = Character.toLowerCase(chars[i]);
        }
        return resultado;
    }

    /** Compatibilidade com a API original. */
    public String converterTextoEmMinusculo(String entrada) {
        return converterTexto(entrada);
    }
}
