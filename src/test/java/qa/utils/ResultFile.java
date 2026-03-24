package qa.utils;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class ResultFile {

    public static void save(String content, String filePath) throws IOException {
        Path path = Path.of(filePath);
        Files.createDirectories(path.getParent()); // create output/folder if missing
        Files.writeString(path, content);
        System.out.println("Results saved to: " + filePath);
    }
}
