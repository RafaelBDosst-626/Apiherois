package br.com.frankstain.herosApi.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public record Connections(
        @JsonProperty("group-affiliation") String groupAffiliation,
        String relatives
) {
}
