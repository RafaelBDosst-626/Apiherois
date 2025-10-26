package br.com.frankstain.herosApi.model;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record Biography(
        @JsonProperty("full-name") String fullName,
        @JsonProperty("first-appearance") String firstAppearance,
        List<String> aliases,
        String publisher,
        String alignment
) {
}
