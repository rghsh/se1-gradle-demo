package de.hsh.se1.gui;

import de.hsh.se1.app.TextService;

import javax.swing.*;
import java.awt.BorderLayout;
import java.nio.file.Path;
import java.nio.file.Paths;

public class EditorApp {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                createAndShowGui(args);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    private static void createAndShowGui(String[] args) throws Exception {

        String fileName = "text.txt";

        for (String arg : args) {
            if (arg.startsWith("--file=")) {
                fileName = arg.substring("--file=".length());
                break;
            }
        }

        Path file = Paths.get(fileName);

        TextService service = new TextService(file);

        JFrame frame = new JFrame("Swing Text Editor");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JTextArea textArea = new JTextArea();
        textArea.setText(service.loadText());

        JButton saveButton = new JButton("Save");
        saveButton.addActionListener(event -> {
            try {
                service.saveText(textArea.getText());
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(
                        frame,
                        "Fehler beim Speichern:\n" + ex.getMessage(),
                        "Fehler",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        });

        frame.setLayout(new BorderLayout());
        frame.add(new JScrollPane(textArea), BorderLayout.CENTER);
        frame.add(saveButton, BorderLayout.SOUTH);

        frame.setSize(400, 300);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
