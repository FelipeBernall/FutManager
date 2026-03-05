package dev.felipe.futmanager.enums;

import lombok.Getter;

@Getter
public enum Position {

    GOLEIRO("Goleiro"),
    LATERAL_DIREITO("Lateral Direito"),
    LATERAL_ESQUERDO("Lateral Esquerdo"),
    ZAGUEIRO("Zagueiro"),
    VOLANTE("Volante"),
    MEIO("Meio campo"),
    PONTA("Ponta"),
    ATACANTE("Atacante"),
    CENTROAVANTE("Centroavante");

    private final String label;

    Position(String label) {
        this.label = label;
    }
}
