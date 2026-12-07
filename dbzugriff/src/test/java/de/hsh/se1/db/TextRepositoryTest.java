package de.hsh.se1.db;

import org.junit.jupiter.api.Test;

import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TextRepositoryTest {
    @Test public void saveAndLoad() throws Exception {
        Path tmpFile = Files.createTempFile("editor-", ".txt");
        TextRepository repository = new TextRepository(tmpFile);
        repository.save("Hallo Gradle");
        String text = repository.load();
        assertEquals("Hallo Gradle", text);
    }
}
