package core;

import academy.AppConfigFactory;
import academy.ConfigSource;
import academy.dto.AppConfig;
import academy.dto.RendererConfig;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class AppConfigFactoryTest {

    @Test
    void create_noArgs_usesDefaults() throws Exception {
        AppConfigFactory factory = new AppConfigFactory();

        AppConfig cfg = factory.create(new String[0]);

        assertEquals(ConfigSource.DEFAULTS, cfg.source());
        RendererConfig r = cfg.rendererConfig();
        assertTrue(r.width() > 0);
        assertTrue(r.height() > 0);
        assertNotNull(cfg.functions());
        assertFalse(cfg.functions().isEmpty());
    }

}
