package br.com.frankstain.herosApi.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record Appearance(
        String gender,
        String race,
        List<String> height,
        List<String> weight,
        @JsonProperty("eye-color") String eyeColor,
        @JsonProperty("hair-color") String hairColor
) {}
