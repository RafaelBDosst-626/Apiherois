package br.com.frankstain.herosApi.principal;

import br.com.frankstain.herosApi.model.ResultadoBusca;
import br.com.frankstain.herosApi.service.ConsumoApi;
import br.com.frankstain.herosApi.service.ConverterDados;

import java.util.Scanner;

public class Principal {
    private Scanner teclado = new Scanner(System.in);

    private final ConsumoApi consumoApi = new ConsumoApi();
    private final ConverterDados converterDados = new ConverterDados();

    private final String ENDERECO = "https://www.superheroapi.com/api.php/cd27399774f2363b03294d496476c8ac/search/";

    public void exibirMenu() {
        while (true) {
            System.out.println("Digite em ingles o nome do heroi");
            var nomeHeroi = teclado.nextLine().trim();
            var nomeHeroiEncoded = nomeHeroi.replace(" ", "%20");
            var json = consumoApi.obterDados(ENDERECO + nomeHeroiEncoded);

            if (nomeHeroi.equals("1")){
                System.out.println("Encerrado");
                break;
            }

            System.out.println("Resposta da API: " + json);

            var resultado = converterDados.obterDados(json, ResultadoBusca.class);

            if ("success".equalsIgnoreCase(resultado.response())) {
                resultado.results().forEach(p -> {
                    System.out.println("ID: " + p.id());
                    System.out.println("Nome: " + p.name());

                    System.out.println("Poderes:");
                    System.out.println("  Inteligência: " + p.powerstats().intelligence());
                    System.out.println("  Força: " + p.powerstats().strength());
                    System.out.println("  Velocidade: " + p.powerstats().speed());
                    System.out.println("  Durabilidade: " + p.powerstats().durability());
                    System.out.println("  Poder: " + p.powerstats().power());
                    System.out.println("  Combate: " + p.powerstats().combat());

                    System.out.println("Biografia:");
                    System.out.println("  Nome completo: " + p.biography().fullName());
                    System.out.println("  Primeira aparição: " + p.biography().firstAppearance());
                    System.out.println("  Aliases: " + String.join(", ", p.biography().aliases()));

                    System.out.println("Aparência:");
                    System.out.println("  Gênero: " + p.appearance().gender());
                    System.out.println("  Raça: " + p.appearance().race());
                    System.out.println("  Altura: " + String.join(" / ", p.appearance().height()));
                    System.out.println("  Peso: " + String.join(" / ", p.appearance().weight()));
                    System.out.println("  Olhos: " + p.appearance().eyeColor());
                    System.out.println("  Cabelo: " + p.appearance().hairColor());

                    System.out.println("  Afiliações: " + p.connections().groupAffiliation());
                    System.out.println("  Familiares: " + p.connections().relatives());

                    System.out.println("-----------------------------");
                });
            } else {
                System.out.println("Erro na busca: " + json);
            }
        }
    }
}

