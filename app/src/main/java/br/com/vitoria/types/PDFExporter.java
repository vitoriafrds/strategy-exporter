package br.com.vitoria.types;

import br.com.vitoria.exporters.Exporter;
import com.itextpdf.text.*;
import com.itextpdf.text.pdf.PdfWriter;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class PDFExporter implements Exporter {

    @Override
    public void export(String content) {
        Document document = new Document();

        try {
            PdfWriter.getInstance(document, Files.newOutputStream(Paths.get("result-extrategy-exporter.pdf")));

            document.open();
            Font font = FontFactory.getFont(FontFactory.TIMES_ROMAN, 25, BaseColor.BLACK);
            Chunk chunk = new Chunk(content, font);

            document.add(chunk);
            document.close();
        } catch (IOException | DocumentException error) {
            throw new RuntimeException("Ocorreu um erro durante a criação do PDF");
        }

    }
}
