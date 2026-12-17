package it.polimi.ingsw.lb03.CLI.printers;

import it.polimi.ingsw.lb03.models.cards.CardItem;
import it.polimi.ingsw.lb03.models.cards.playable.PlayableCardBackside;

import static it.polimi.ingsw.lb03.CLI.CLIUtil.RESET_COLOR;

public class PlayableCardBacksidePrinter extends PlayableCardFacePrinter {
    private static String emojiResources;
    private int resourcesLenght;

    public PlayableCardBacksidePrinter(PlayableCardBackside backside) {
        emojiCorners = backside.getCornersAsEmojis();
        emojiResources = collectionToEmoji(backside.getPermanentItems());
        resourcesLenght = backside.getPermanentItems().getCollectionLenght();
        CardItem resourceType = backside.getResourceType();
        if (resourceType == null) {
            // Starter Cards can have null resourceType
            color = RESET_COLOR;
        } else {
            color = resourceType.getColor();
        }
    }

    @Override
    public void printCard() {
        System.out.println(color);
        System.out.println("╔═══════╦═══════════════╦═══════╗");
        System.out.println("║   " + emojiCorners[0] + "\t║\t\t\t\t║   " + emojiCorners[1] + "\t║");
        System.out.println("╠═══════╩═══════════════╩═══════╣");
        System.out.println("║\t\t\t\t\t\t\t\t║");
        switch (resourcesLenght) {
            case 2 -> System.out.println("║\t\t\t   " + emojiResources + "\t\t\t\t║");
            case 3 -> System.out.println("║\t\t\t " + emojiResources + "\t\t\t║");
            default -> System.out.println("║\t\t\t\t" + emojiResources + "\t\t\t\t║");
        }
        System.out.println("║\t\t\t\t\t\t\t\t║");
        System.out.println("╠═══════╦═══════════════╦═══════╣");
        System.out.println("║  " + emojiCorners[3] + "\t║\t\t\t\t║   " + emojiCorners[2] + "\t║");
        System.out.println("╚═══════╩═══════════════╩═══════╝");
        System.out.println(RESET_COLOR);
    }
}


