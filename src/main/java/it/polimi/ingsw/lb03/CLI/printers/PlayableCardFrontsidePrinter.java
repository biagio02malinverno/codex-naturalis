package it.polimi.ingsw.lb03.CLI.printers;

import it.polimi.ingsw.lb03.models.cards.CardItem;
import it.polimi.ingsw.lb03.models.cards.playable.PlayableCardFrontside;

import static it.polimi.ingsw.lb03.CLI.CLIUtil.RESET_COLOR;

public class PlayableCardFrontsidePrinter extends PlayableCardFacePrinter {

    public PlayableCardFrontsidePrinter(PlayableCardFrontside frontside) {
        emojiCorners = frontside.getCornersAsEmojis();
        CardItem resourceType = frontside.getResourceType();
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
        System.out.println("║  " + emojiCorners[0] + "\t║\t\t\t\t║   " + emojiCorners[1] + "\t║");
        System.out.println("╠═══════╩═══════════════╩═══════╣");
        System.out.println("║\t\t\t\t\t\t\t\t║");
        System.out.println("║\t\t\t\t\t\t\t\t║");
        System.out.println("║\t\t\t\t\t\t\t\t║");
        System.out.println("╠═══════╦═══════════════╦═══════╣");
        System.out.println("║  " + emojiCorners[3] + "\t║\t\t\t\t║   " + emojiCorners[2] + "\t║");
        System.out.println("╚═══════╩═══════════════╩═══════╝");
        System.out.println(RESET_COLOR);
    }
}
