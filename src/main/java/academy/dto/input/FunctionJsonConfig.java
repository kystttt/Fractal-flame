package academy.dto.input;

/**
 * Описание вариации из JSON-конфига
 *
 * @param name имя вариации
 * @param weight вес
 */
public record FunctionJsonConfig(String name, double weight) { }
