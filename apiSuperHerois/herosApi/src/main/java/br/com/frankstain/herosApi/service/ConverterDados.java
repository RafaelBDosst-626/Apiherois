package br.com.frankstain.herosApi.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class ConverterDados {
    private ObjectMapper mapper = new ObjectMapper();

    public <T> T obterDados(String json, Class<T> classe){
        if (json.trim().startsWith("<")){
            throw new RuntimeException("A API retornou HTML em vez de JSON" + json);
        }
        try {
            return mapper.readValue(json, classe);
        } catch (JsonProcessingException e){
            throw new RuntimeException("Erro em converter JSON " + json, e);
        }
    }
}
