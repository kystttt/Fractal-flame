package academy.dto;

import academy.core.VariationType;

/**
 * Описывает тип вариции, вес и аффинку одной функции из CLI
 */
public record CliFunctionSpec(
    VariationType type,
    double probability,
    double[] affine // длина 6: a,b,c,d,e,f
) { }
