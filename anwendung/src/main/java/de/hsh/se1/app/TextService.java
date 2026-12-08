package de.hsh.se1.app;

import java.nio.file.Path;

import de.hsh.se1.db.TextRepository;

public class TextService {

    private final TextRepository repository;

    public TextService(Path file) {
        this.repository = new TextRepository(file);
    }

    public String loadText() throws Exception {
        return repository.load() + "X";
    }

    public void saveText(String text) throws Exception {
        repository.save(text);
    }
}