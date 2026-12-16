import java.util.Scanner;

public class Leitura {
    static void main() {
        Scanner leitura = new Scanner(System.in); // Essa linha cria um objeto chamado leitura para ler dados que o usuário digita no teclado

        System.out.println("Digite seu filme favorito");
        String filme = leitura.nextLine(); // nextLine, ler texto.
        System.out.println("Digite o ano de lancamento do filme");
        int anoLancamento = leitura.nextInt(); // nextInt ler valor inteiro.
        System.out.println("Digite sua avaliação para o filme ");
        double avaliacao = leitura.nextDouble(); // para ler um número decimal.

        System.out.println(filme);
        System.out.println(anoLancamento);
        System.out.println(avaliacao);


        System.out.println(filme);

    }
}
