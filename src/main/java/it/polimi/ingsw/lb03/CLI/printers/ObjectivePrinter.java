package it.polimi.ingsw.lb03.CLI.printers;

import it.polimi.ingsw.lb03.models.cards.conditions.CardArrangement;
import it.polimi.ingsw.lb03.models.cards.conditions.PointConditionType;
import it.polimi.ingsw.lb03.models.cards.objective.ObjectiveCard;

import static it.polimi.ingsw.lb03.CLI.CLIUtil.*;

public class ObjectivePrinter {
    private final PointConditionType condition;
    private final CardArrangement arrangement;

    public ObjectivePrinter(ObjectiveCard card) {
        this.condition = card.getConditionAsType();
        arrangement = card.getArrangement();
    }

    public void print() {
        switch (this.condition) {
            case FUNGI_COND:
                System.out.println("OBJECTIVE: \t" + TWO_EMOJI + RED_COLOR + " points for each set of");
                System.out.println("\t" + condition.getObjectivePointConditionEmoji() + RESET_COLOR);
                break;
            case PLANT_COND:
                System.out.println("OBJECTIVE: \t" + TWO_EMOJI + GREEN_COLOR + " points for each set of");
                System.out.println("\t" + condition.getObjectivePointConditionEmoji() + RESET_COLOR);
                break;
            case ANIMAL_COND:
                System.out.println("OBJECTIVE: \t" + TWO_EMOJI + CYAN_COLOR + " points for each set of");
                System.out.println("\t" + condition.getObjectivePointConditionEmoji() + RESET_COLOR);
                break;
            case INSECT_COND:
                System.out.println("OBJECTIVE: \t" + TWO_EMOJI + PURPLE_COLOR + " points for each set of");
                System.out.println("\t" + condition.getObjectivePointConditionEmoji() + RESET_COLOR);
                break;
            case OBJECTS_COND:
                System.out.println("OBJECTIVE: \t" + THREE_EMOJI + " points for each set of");
                System.out.println("\t" + condition.getObjectivePointConditionEmoji());
                break;
            default: //QUILL,INKWELL,MANUSCRIPT
                System.out.println("OBJECTIVE: \t" + TWO_EMOJI + " points for each set of");
                System.out.println("\t" + condition.getObjectivePointConditionEmoji());
                break;
            case ARRANGEMENT_COND:
                switch (arrangement) {
                    case FUNGI_RIGHT_DIAG:
                        System.out.println("OBJECTIVE: \t" + TWO_EMOJI + RED_COLOR + " points for each set of");
                        System.out.println(RED_COLOR +
                                "\t        ████\n" +
                                "\t    ████\n" +
                                "\t████" + RESET_COLOR);
                        break;
                    case PLANT_LEFT_DIAG:
                        System.out.println("OBJECTIVE: \t" + TWO_EMOJI + GREEN_COLOR + " points for each set of");
                        System.out.println(GREEN_COLOR +
                                "\t████\n" +
                                "\t    ████\n" +
                                "\t        ████" + RESET_COLOR);
                        break;
                    case ANIMAL_RIGHT_DIAG:
                        System.out.println("OBJECTIVE: \t" + TWO_EMOJI + CYAN_COLOR + " points for each set of");
                        System.out.println(CYAN_COLOR +
                                "\t        ████\n" +
                                "\t    ████\n" +
                                "\t████" + RESET_COLOR);
                        break;
                    case INSECT_LEFT_DIAG:
                        System.out.println("OBJECTIVE: \t" + TWO_EMOJI + PURPLE_COLOR + " points for each set of");
                        System.out.println(PURPLE_COLOR +
                                "\t████\n" +
                                "\t    ████\n" +
                                "\t        ████" + RESET_COLOR);
                        break;
                    case FUNGI_PATTERN:
                        System.out.println("OBJECTIVE: \t" + THREE_EMOJI + RED_COLOR + " points for each set of");
                        System.out.println(RED_COLOR +
                                "\t████\n" +
                                "\t████\n" + GREEN_COLOR +
                                "\t    ████" + RESET_COLOR);
                        break;
                    case PLANT_PATTERN:
                        System.out.println("OBJECTIVE: \t" + THREE_EMOJI + GREEN_COLOR + " points for each set of");
                        System.out.println(GREEN_COLOR +
                                "\t    ████\n" +
                                "\t    ████\n" + PURPLE_COLOR +
                                "\t████" + RESET_COLOR);
                        break;
                    case ANIMAL_PATTERN:
                        System.out.println("OBJECTIVE: \t" + THREE_EMOJI + CYAN_COLOR + " points for each set of");
                        System.out.println(RED_COLOR +
                                "\t    ████\n" + CYAN_COLOR +
                                "\t████\n" +
                                "\t████" + RESET_COLOR);
                        break;
                    case INSECT_PATTERN:
                        System.out.println("OBJECTIVE: \t" + THREE_EMOJI + PURPLE_COLOR + " points for each set of");
                        System.out.println(CYAN_COLOR +
                                "\t████\n" + PURPLE_COLOR +
                                "\t    ████\n" +
                                "\t    ████" + RESET_COLOR);
                        break;
                }
        }
    }
}

