package core;

import academy.cli.CliParser;
import academy.dto.CliConfig;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class CliParserTest {

    @Test
    void parse_shouldFillAllProvidedOptions() {
        String[] args = {
            "-w", "800",
            "--height", "600",
            "-i", "100000",
            "--seed", "42",
            "-t", "4",
            "-o", "out.png",
            "-f", "swirl:1.0,horseshoe:0.8",
            "-ap", "1,0,0,0,1,0",
            "--config", "config/config.json",
            "-g", "2.2"
        };

        CliConfig cfg = CliParser.parse(args);

        assertEquals(800, cfg.width());
        assertEquals(600, cfg.height());
        assertEquals(100000L, cfg.iterations());
        assertEquals(42L, cfg.seed());
        assertEquals(4, cfg.threads());
        assertEquals("out.png", cfg.outputPath());
        assertEquals("swirl:1.0,horseshoe:0.8", cfg.functionsSpec());
        assertEquals("1,0,0,0,1,0", cfg.affineSpec());
        assertEquals("config/config.json", cfg.configPath());
        assertEquals(2.2, cfg.gamma());
    }

    @Test
    void parse_shouldLeaveFieldsNull_whenOptionsAreMissing() {
        String[] args = { "-w", "400" };

        CliConfig cfg = CliParser.parse(args);

        assertEquals(400, cfg.width());
        assertNull(cfg.height());
        assertNull(cfg.iterations());
        assertNull(cfg.seed());
        assertNull(cfg.threads());
        assertNull(cfg.outputPath());
        assertNull(cfg.functionsSpec());
        assertNull(cfg.affineSpec());
        assertNull(cfg.configPath());
        assertNull(cfg.gamma());
    }
}
