package it.polimi.ingsw.lb03.models.cards;

import static it.polimi.ingsw.lb03.CLI.CLIUtil.*;

public enum CardItem {
    PLANT, ANIMAL, FUNGI, INSECT, QUILL, INKWELL, MANUSCRIPT;

    public boolean isResource() {
        return this == PLANT || this == ANIMAL || this == FUNGI || this == INSECT;
    }

    public boolean isObject() {
        return this == QUILL || this == INKWELL || this == MANUSCRIPT;
    }

    public String getEmoji() {
        return switch (this) {
            case FUNGI -> FUNGI_EMOJI;
            case PLANT -> PLANT_EMOJI;
            case ANIMAL -> ANIMAL_EMOJI;
            case INSECT -> INSECT_EMOJI;
            case QUILL -> QUILL_EMOJI;
            case INKWELL -> INKWELL_EMOJI;
            case MANUSCRIPT -> MANUSCRIPT_EMOJI;
        };
    }

    public String getColor() {
        return switch (this) {
            case FUNGI -> RED_COLOR;
            case PLANT -> GREEN_COLOR;
            case ANIMAL -> CYAN_COLOR;
            case INSECT -> PURPLE_COLOR;
            default -> null;
        };
    }
}
