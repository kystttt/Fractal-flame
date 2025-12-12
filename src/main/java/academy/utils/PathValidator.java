package academy.utils;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Валидирует путь, заданный для чтения файла
 */
public class PathValidator {

    private PathValidator(){}

    /**
     * Валидирует заданный путь
     * @param path путь до файла
     * @return возращает true|false в зависимости от доступности файла
     */
    public static boolean isValid(Path path) {
        if (path == null){
            return false;
        }
        return Files.exists(path) && Files.isRegularFile(path);
    }
}
