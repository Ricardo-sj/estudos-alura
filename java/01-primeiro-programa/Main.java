public class Main{
    public static void main(String[] args) {

       System.out.println("Esse é o Screen Match");
       System.out.println("Filme: Top Gun: Maverick");

       int anoDeLancamento = 2022; //Atribui o valor a variável ano de Lançamento.
       System.out.println("Ano de Lançamento: " + anoDeLancamento);
       boolean incluindoNoPlano = true;
       double notaDoFilme = 8.1;

        String nome = "Ricardo";
        String genero = "Masculino";
        int idade = 43;
        int altura = 158;
        double valor = 55.9999;

        System.out.println(String.format(
                "Meu nome é %s, sou do gênero %s, tenho %d anos, tenho %d de altura e hoje gastei %.2f reais com almoço",
                nome, genero, idade, altura, valor
        ));
    }

}