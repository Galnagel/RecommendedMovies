package src.files;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;


public class File {

    private static final String FILE_PATH = "C:\\Users\\Gal Nagal\\Downloads\\movies.csv";

    private static void appendToFile(String line) {
        try {
            Files.writeString(Path.of(FILE_PATH), line, StandardCharsets.UTF_8, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static void writeIntoFile(String text) {
        try {
            Files.writeString(Path.of(FILE_PATH), text);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static void writeIntoFile(ArrayList<String> lines) {
        java.io.File file = new java.io.File(FILE_PATH);
        try {
            Files.write(file.toPath(), lines);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    public void writeCsvWithUtf8Bom(Path file) throws IOException {
        try (OutputStream os = Files.newOutputStream(file, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING)) {
            // UTF-8 BOM
            os.write(0xEF);
            os.write(0xBB);
            os.write(0xBF);

            os.write("".getBytes(StandardCharsets.UTF_8));
        }
    }

}