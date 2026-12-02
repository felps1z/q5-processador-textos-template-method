/** Demonstra o funcionamento da solucao com Template Method. */
public class ProcessadorTextoDemo {
    public static void main(String[] args) {
        String entrada = "Ola, Mundo! Padrao Template Method.";

        ProcessadorTexto maiuscula = new TudoMaiuscula();
        ProcessadorTexto minuscula = new TudoMinuscula();

        System.out.println("Entrada:   " + entrada);
        System.out.println("Maiuscula: " + maiuscula.converterTexto(entrada));
        System.out.println("Minuscula: " + minuscula.converterTexto(entrada));

        // API original preservada:
        System.out.println("Maiuscula (API original): "
                + ((TudoMaiuscula) maiuscula).converterTextoEmMaiusculo(entrada));
        System.out.println("Minuscula (API original): "
                + ((TudoMinuscula) minuscula).converterTextoEmMinusculo(entrada));
    }
}
