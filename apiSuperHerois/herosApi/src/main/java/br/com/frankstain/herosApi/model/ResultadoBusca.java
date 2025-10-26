package br.com.frankstain.herosApi.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record ResultadoBusca(
        String response,
        @JsonProperty("results-for") String resultsfor,
        List<DadosPersonagem> results
) {
}
