package it.polimi.ingsw.lb03.CLI.printers;

import it.polimi.ingsw.lb03.models.cards.conditions.PointConditionType;
import it.polimi.ingsw.lb03.models.cards.playable.PlayableGoldCardFrontside;

import static it.polimi.ingsw.lb03.CLI.CLIUtil.RESET_COLOR;

public class PlayableGoldCardFrontsidePrinter extends PlayableCardFrontsidePrinter {
    private static String emojiPointCondition;
    private static String emojiRequiredResources;
    private static String emojiPoints;
    private boolean noCondition = false;
    private int requiredResourcesLength;

    public PlayableGoldCardFrontsidePrinter(PlayableGoldCardFrontside frontside) {
        super(frontside);
        if (frontside.getConditionAsType() == PointConditionType.NO_COND) {
            noCondition = true;
        } else {
            emojiPointCondition = frontside.getConditionAsType().getGoldPointConditionEmoji();
        }
        emojiPoints = pointsToEmoji(frontside.getCardPoints());
        if (frontside.getRequiredResources() == null) {
            requiredResourcesLength = 0;
        } else {
            emojiRequiredResources = collectionToEmoji(frontside.getRequiredResources());
            requiredResourcesLength = frontside.getRequiredResources().getCollectionLenght();
        }
    }

    @Override
    public void printCard() {
        System.out.println(color);
        System.out.println("╔═══════╦═══════════════╦═══════╗");
        if (noCondition) {
            System.out.println("║  " + emojiCorners[0] + "\t║\t\t" + emojiPoints + "\t\t║   " + emojiCorners[1] + "\t║");
        } else {
            System.out.println("║  " + emojiCorners[0] + "\t║\t  " + emojiPoints + " " + emojiPointCondition + "\t║   " + emojiCorners[1] + "\t║");
        }
        System.out.println("╠═══════╩═══════════════╩═══════╣");
        System.out.println("║\t\t\t\t\t\t\t\t║");
        System.out.println("║\t\t\t\t\t\t\t\t║");
        System.out.println("║\t\t\t\t\t\t\t\t║");
        System.out.println("╠═══════╦═══════════════╦═══════╣");
        switch (requiredResourcesLength) {
            case 0 -> System.out.println("║  " + emojiCorners[3] + "\t║\t\t\t\t║   " + emojiCorners[2] + "\t║");
            case 3 ->
                    System.out.println("║  " + emojiCorners[3] + "\t║\t " + emojiRequiredResources + "\t\t║   " + emojiCorners[2] + "\t║");
            case 4 ->
                    System.out.println("║  " + emojiCorners[3] + "\t║   " + emojiRequiredResources + "\t║   " + emojiCorners[2] + "\t║");
            case 5 ->
                    System.out.println("║  " + emojiCorners[3] + "\t║  " + emojiRequiredResources + "\t║   " + emojiCorners[2] + "\t║");
            default ->
                    System.out.println("║  " + emojiCorners[3] + "\t║ " + emojiRequiredResources + "\t\t║   " + emojiCorners[2] + "\t║");
        }
        System.out.println("╚═══════╩═══════════════╩═══════╝");
        System.out.println(RESET_COLOR);
    }
}

