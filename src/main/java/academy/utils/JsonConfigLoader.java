package academy.utils;

import academy.dto.input.FlameJsonConfig;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.io.IOException;
import java.nio.file.Path;

/**
 * Подгружает параметры, заданные в JSON-файлике
 */
public class JsonConfigLoader {
    private static final Logger log = LoggerFactory.getLogger(JsonConfigLoader.class);
    private JsonConfigLoader(){}

    /**
     * Ситывает конфиг из файла и возвращает в виде DTO
     * @param path путь до JSON файла
     * @return возвращает размапленный конфиг
     * @throws IOException возвращает исключение, в случае, если путь не существует или
     * проблема с доступом к нему
     */
    public static FlameJsonConfig load(Path path) throws IOException {
        log.info("Loading JSON config from: {}", path);
        if (!PathValidator.isValid(path)){
            log.error("Config path is invalid: {}", path);
            throw new IllegalArgumentException("Invalid config path: " + path);
        }
        ObjectMapper mapper = new ObjectMapper();
        try {
            FlameJsonConfig cfg = mapper.readValue(path.toFile(), FlameJsonConfig.class);
            log.info("JSON config successfully loaded");
            return cfg;
        } catch (IOException e) {
            log.error("Error while parsing JSON config from {}", path, e);
            throw e;
        }
    }
}
