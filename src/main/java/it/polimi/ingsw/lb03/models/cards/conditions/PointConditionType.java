package it.polimi.ingsw.lb03.models.cards.conditions;

import static it.polimi.ingsw.lb03.CLI.CLIUtil.*;

public enum PointConditionType {
    NO_COND,
    CORNERS_COND,
    QUILL_COND,
    INKWELL_COND,
    MANUSCRIPT_COND,
    FUNGI_COND,
    PLANT_COND,
    ANIMAL_COND,
    INSECT_COND,
    OBJECTS_COND,
    ARRANGEMENT_COND;

    /**
     * For Gold Cards purposes only
     *
     * @return the Gold Card condition as an emoji string
     */
    public String getGoldPointConditionEmoji() {
        return switch (this) {
            case CORNERS_COND -> CORNER_COVER_EMOJI;
            case QUILL_COND -> QUILL_EMOJI;
            case INKWELL_COND -> INKWELL_EMOJI;
            case MANUSCRIPT_COND -> MANUSCRIPT_EMOJI;
            case NO_COND -> "";
            default -> null;
        };
    }

    /**
     * For Objective Cards purposes only
     *
     * @return the Objective Card condition as an emoji string
     */
    public String getObjectivePointConditionEmoji() {
        return switch (this) {
            case FUNGI_COND -> FUNGI_EMOJI + FUNGI_EMOJI + FUNGI_EMOJI;
            case PLANT_COND -> PLANT_EMOJI + PLANT_EMOJI + PLANT_EMOJI;
            case ANIMAL_COND -> ANIMAL_EMOJI + ANIMAL_EMOJI + ANIMAL_EMOJI;
            case INSECT_COND -> INSECT_EMOJI + INSECT_EMOJI + INSECT_EMOJI;
            case QUILL_COND -> QUILL_EMOJI + QUILL_EMOJI;
            case INKWELL_COND -> INKWELL_EMOJI + INKWELL_EMOJI;
            case MANUSCRIPT_COND -> MANUSCRIPT_EMOJI + MANUSCRIPT_EMOJI;
            case OBJECTS_COND -> QUILL_EMOJI + INKWELL_EMOJI + MANUSCRIPT_EMOJI;
            default -> null;
        };
    }
}