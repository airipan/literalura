package com.literalura.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.literalura.model.Autor;
import com.literalura.model.Libro;
import org.springframework.stereotype.Service;

import java.net.http.*;
import java.net.URI;
import java.io.IOException;

@Service
public class GutendexClient {

    private final HttpClient client = HttpClient.newHttpClient();
    private final ObjectMapper mapper = new ObjectMapper();

    public Libro buscarLibroPorTitulo(String titulo) throws IOException, InterruptedException {
        String url = "https://gutendex.com/books/?search=" + titulo.replace(" ", "%20");

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        JsonNode root = mapper.readTree(response.body());
        JsonNode first = root.get("results").get(0);

        Libro libro = new Libro();
        libro.setTitulo(first.get("title").asText());
        libro.setIdioma(first.get("languages").get(0).asText());
        libro.setDescargas(first.get("download_count").asInt());

        JsonNode authorNode = first.get("authors").get(0);
        Autor autor = new Autor();
        autor.setNombre(authorNode.get("name").asText());
        autor.setNacimiento(authorNode.get("birth_year").isNull() ? null : authorNode.get("birth_year").asInt());
        autor.setFallecimiento(authorNode.get("death_year").isNull() ? null : authorNode.get("death_year").asInt());

        libro.setAutor(autor);

        return libro;
    }
}
