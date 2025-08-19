package br.com.vitoria;

import br.com.vitoria.types.JsonExporter;
import br.com.vitoria.types.PDFExporter;

public class App {
    public static void main( String[] args) {
        var type = args[0];

        var content = "teste";

        switch (type) {
            case "pdf" -> new PDFExporter().export(content);
            case "json" -> new JsonExporter().export(content);
            default -> System.out.println(content);
        }
    }
}
