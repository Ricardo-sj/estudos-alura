ublic class Main {
    public static void main(String[] args) {
        System.out.println("Esse é o Screen Match");
        System.out.println("Filme: Top Gun: Maverick");

        int anoDeLancamento = 2022;
        System.out.println("Ano de lançamento: " + anoDeLancamento);
        boolean incluidoNoPlano = true;
        double notaDoFilme =8.1;
        //Média calculada pelas 3 notas da Jack, Paulo e Suelem

        double media = (9.8 + 6.3 + 8.0)/3;
        System.out.println(media);
        String sinopse;
        sinopse = """
                Filme Top Gun
                Filme de aventura com galã dos anos 80
                Muito bom!
                Ano de lançamento
                """ + anoDeLancamento;
        System.out.println(sinopse);

        int classificacao = (int) (media /2);
        System.out.println(classificacao);
    }
}

        /*String nome = "Ricardo";
        String genero = "Masculino";
        int idade = 43;
        int altura = 158;
        double valor = 55.9999;

        System.out.println(String.format(
                "Meu nome é %s, sou do gênero %s, tenho %d anos, tenho %d de altura e hoje gastei %.2f reais com almoço",
                nome, genero, idade, altura, valor */
        ));
    }

}