package core;

import academy.dto.input.FlameJsonConfig;
import academy.utils.JsonConfigLoader;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class JsonConfigLoaderTest {

    @TempDir
    Path tempDir;

    @Test
    void load_shouldReadValidConfig() throws IOException {
        String json = """
            {
              "size": { "width": 200, "height": 150 },
              "iteration_count": 1000,
              "output_path": "result.png",
              "threads": 2,
              "seed": 123.0,
              "functions": [
                { "name": "linear", "weight": 1.0 }
              ],
              "affine_params": [
                { "a": 1.0, "b": 0.0, "c": 0.0,
                  "d": 0.0, "e": 1.0, "f": 0.0 }
              ]
            }
            """;

        Path file = tempDir.resolve("config.json");
        Files.writeString(file, json);

        FlameJsonConfig cfg = JsonConfigLoader.load(file);

        assertEquals(200, cfg.size().width());
        assertEquals(150, cfg.size().height());
        assertEquals(1000L, cfg.iteration_count());
        assertEquals("result.png", cfg.output_path());
        assertEquals(2, cfg.threads());
        assertEquals(123.0, cfg.seed());
        assertEquals(1, cfg.functions().size());
        assertEquals(1, cfg.affine_params().size());
    }

    @Test
    void load_shouldThrowOnInvalidPath() {
        Path nonExisting = tempDir.resolve("no-such-file.json");

        IllegalArgumentException ex = assertThrows(
            IllegalArgumentException.class,
            () -> JsonConfigLoader.load(nonExisting)
        );

        assertTrue(ex.getMessage().contains("Invalid config path"));
    }
}
