package br.com.frankstain.herosApi.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record DadosPersonagem(
        String id,
        String name,
        Powerstats powerstats,
        Biography biography,
        Appearance appearance,
        Connections connections
) {
}
