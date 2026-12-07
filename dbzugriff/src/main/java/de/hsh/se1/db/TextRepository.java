package de.hsh.se1.db;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class TextRepository {

    private static final Log LOG =
            LogFactory.getLog(TextRepository.class);

    private final Path file;

    public TextRepository(Path file) {
        this.file = file;
    }

    public String load() throws IOException {
        LOG.info("Lade Text aus " + file);
        return Files.exists(file)
                ? Files.readString(file)
                : "";
    }

    public void save(String text) throws IOException {
        LOG.info("Speichere Text nach " + file);
        Files.writeString(file, text);
    }
}