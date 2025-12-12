package academy.dto;

import academy.ConfigSource;
import java.util.List;

/**
 * Итоговая конфигурация
 * @param rendererConfig параметры рендера
 * @param functions список функций пламени
 * @param outputPath путь, по которому сохраняется изображение
 * @param source источник, откуда были взяты параметры
 */
public record AppConfig(
    RendererConfig rendererConfig,
    List<FlameFunction> functions,
    String outputPath,
    ConfigSource source
) { }
