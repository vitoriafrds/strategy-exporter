package br.com.vitoria.types;

import br.com.vitoria.exporters.Exporter;
import br.com.vitoria.wrappers.DataWrapper;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class JsonExporter implements Exporter {
    @Override
    public void export(String content) {
        ObjectMapper mapper = new ObjectMapper();

        try {
           String json = mapper.writeValueAsString(new DataWrapper<>(content));
            System.out.println(json);
        } catch (JsonProcessingException error) {
            throw new RuntimeException("Ocorreu um erro durante a escrita do json");
        }

    }
}
