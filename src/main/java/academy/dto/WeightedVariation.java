package academy.dto;

import academy.core.Variation.Variation;

/**
 * Пара - вариация и ее вес для одной трансформации
 *
 * @param variation вариация
 * @param weight вес
 */
public record WeightedVariation(Variation variation, double weight) {}
