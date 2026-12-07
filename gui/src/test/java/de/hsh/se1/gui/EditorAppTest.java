package de.hsh.se1.gui;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class EditorAppTest {
	// Hier würde man eigentlich einen GUI-Test programmieren.
	// Stattdessen fügen wir eine ganz einfach Testmethode ein, die lediglich
	// die Existenz der Hauptklasse prüft.
	
    @Test public void mainClassName() {
		Class<?> clazz = assertDoesNotThrow(() -> {
			return Class.forName("de.hsh.se1.gui.EditorApp");
		});
		assertNotNull(clazz);
    }
}
