package de.hsh.se1.app;

import org.junit.jupiter.api.Test;

import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TextServiceTest {
    @Test public void loadAndSaveText() throws Exception {
        Path tmpFile = Files.createTempFile("editor-", ".txt");
        TextService service = new TextService(tmpFile);
        service.saveText("Service Test");
        assertEquals("Service Test", service.loadText());
    }
}
