package it.polimi.ingsw.lb03.utils;

import it.polimi.ingsw.lb03.models.GameItemsCollection;
import it.polimi.ingsw.lb03.models.cards.CardItem;
import it.polimi.ingsw.lb03.models.cards.conditions.ArrangementCardPointsCondition;
import it.polimi.ingsw.lb03.models.cards.conditions.CardArrangement;
import it.polimi.ingsw.lb03.models.cards.conditions.CornersCoveredCardPointsCondition;
import it.polimi.ingsw.lb03.models.cards.conditions.ItemsCardPointsCondition;
import it.polimi.ingsw.lb03.models.cards.objective.ObjectiveCard;
import it.polimi.ingsw.lb03.models.cards.playable.*;
import it.polimi.ingsw.lb03.models.cards.playable.corners.*;

import java.util.ArrayList;
import java.util.List;

/**
 * This class generates the deck of cards for the game
 */
public final class GenerateDeck {
    private static final CardItem animalResource = CardItem.ANIMAL;
    private static final CardItem fungiResource = CardItem.FUNGI;
    private static final CardItem plantResource = CardItem.PLANT;
    private static final CardItem insectResource = CardItem.INSECT;

    private static final ResourceCardCorner animalCorner = new ResourceCardCorner(animalResource);
    private static final ResourceCardCorner fungiCorner = new ResourceCardCorner(fungiResource);
    private static final ResourceCardCorner plantCorner = new ResourceCardCorner(plantResource);
    private static final ResourceCardCorner insectCorner = new ResourceCardCorner(insectResource);

    private static final CardItem quillObject = CardItem.QUILL;
    private static final CardItem inkwellObject = CardItem.INKWELL;
    private static final CardItem manuscriptObject = CardItem.MANUSCRIPT;

    private static final ObjectCardCorner quillCorner = new ObjectCardCorner(quillObject);
    private static final ObjectCardCorner inkwellCorner = new ObjectCardCorner(inkwellObject);
    private static final ObjectCardCorner manuscriptCorner = new ObjectCardCorner(manuscriptObject);

    private static final EmptyCardCorner emptyCorner = new EmptyCardCorner();
    private static final HiddenCardCorner hiddenCorner = new HiddenCardCorner();

    public static ArrayList<ResourceCard> generateResourceCards() {
        // Fungi
        PlayableCardFrontside card01Frontside = new PlayableCardFrontside(CardItem.FUNGI,
                new CardCorners(fungiCorner, emptyCorner, hiddenCorner, fungiCorner),
                "front_resource_1.png"
        );
        PlayableCardBackside card01Backside = new PlayableCardBackside(CardItem.FUNGI,
                new CardCorners(emptyCorner, emptyCorner, emptyCorner, emptyCorner),
                "back_resource_fungi.png",
                new CardItem[]{fungiResource}
        );

        PlayableCardFrontside card02Frontside = new PlayableCardFrontside(CardItem.FUNGI,
                new CardCorners(fungiCorner, fungiCorner, emptyCorner, hiddenCorner),
                "front_resource_2.png"
        );
        PlayableCardBackside card02Backside = new PlayableCardBackside(CardItem.FUNGI,
                new CardCorners(emptyCorner, emptyCorner, emptyCorner, emptyCorner),
                "back_resource_fungi.png",
                new CardItem[]{fungiResource}
        );

        PlayableCardFrontside card03Frontside = new PlayableCardFrontside(CardItem.FUNGI,
                new CardCorners(emptyCorner, hiddenCorner, fungiCorner, fungiCorner),
                "front_resource_3.png"
        );
        PlayableCardBackside card03Backside = new PlayableCardBackside(CardItem.FUNGI,
                new CardCorners(emptyCorner, emptyCorner, emptyCorner, emptyCorner),
                "back_resource_fungi.png",
                new CardItem[]{fungiResource}
        );

        PlayableCardFrontside card04Frontside = new PlayableCardFrontside(CardItem.FUNGI,
                new CardCorners(hiddenCorner, fungiCorner, fungiCorner, emptyCorner),
                "front_resource_4.png"
        );
        PlayableCardBackside card04Backside = new PlayableCardBackside(CardItem.FUNGI,
                new CardCorners(emptyCorner, emptyCorner, emptyCorner, emptyCorner),
                "back_resource_fungi.png",
                new CardItem[]{fungiResource}
        );

        PlayableCardFrontside card05Frontside = new PlayableCardFrontside(CardItem.FUNGI,
                new CardCorners(hiddenCorner, quillCorner, fungiCorner, plantCorner), "front_resource_5.png");
        PlayableCardBackside card05Backside = new PlayableCardBackside(CardItem.FUNGI,
                new CardCorners(emptyCorner, emptyCorner, emptyCorner, emptyCorner),
                "back_resource_fungi.png",
                new CardItem[]{fungiResource}
        );

        PlayableCardFrontside card06Frontside = new PlayableCardFrontside(CardItem.FUNGI,
                new CardCorners(inkwellCorner, fungiCorner, animalCorner, hiddenCorner), "front_resource_6.png");
        PlayableCardBackside card06Backside = new PlayableCardBackside(CardItem.FUNGI,
                new CardCorners(emptyCorner, emptyCorner, emptyCorner, emptyCorner),
                "back_resource_fungi.png",
                new CardItem[]{fungiResource}
        );

        PlayableCardFrontside card07Frontside = new PlayableCardFrontside(CardItem.FUNGI,
                new CardCorners(fungiCorner, insectCorner, emptyCorner, manuscriptCorner), "front_resource_7.png");
        PlayableCardBackside card07Backside = new PlayableCardBackside(CardItem.FUNGI,
                new CardCorners(emptyCorner, emptyCorner, emptyCorner, emptyCorner),
                "back_resource_fungi.png",
                new CardItem[]{fungiResource}
        );

        PlayableCardFrontside card08Frontside = new PlayableGoldCardFrontside(CardItem.FUNGI,
                new CardCorners(emptyCorner, fungiCorner, hiddenCorner, emptyCorner), "front_resource_8.png", 1);
        PlayableCardBackside card08Backside = new PlayableCardBackside(CardItem.FUNGI,
                new CardCorners(emptyCorner, emptyCorner, emptyCorner, emptyCorner),
                "back_resource_fungi.png",
                new CardItem[]{fungiResource}
        );

        PlayableCardFrontside card09Frontside = new PlayableGoldCardFrontside(CardItem.FUNGI,
                new CardCorners(fungiCorner, hiddenCorner, emptyCorner, emptyCorner), "front_resource_9.png", 1);
        PlayableCardBackside card09Backside = new PlayableCardBackside(CardItem.FUNGI,
                new CardCorners(emptyCorner, emptyCorner, emptyCorner, emptyCorner),
                "back_resource_fungi.png",
                new CardItem[]{fungiResource}
        );

        PlayableCardFrontside card10Frontside = new PlayableGoldCardFrontside(CardItem.FUNGI,
                new CardCorners(hiddenCorner, emptyCorner, emptyCorner, fungiCorner), "front_resource_10.png", 1);
        PlayableCardBackside card10Backside = new PlayableCardBackside(CardItem.FUNGI,
                new CardCorners(emptyCorner, emptyCorner, emptyCorner, emptyCorner),
                "back_resource_fungi.png",
                new CardItem[]{fungiResource}
        );

        // Plant
        PlayableCardFrontside card11Frontside = new PlayableCardFrontside(CardItem.PLANT,
                new CardCorners(plantCorner, emptyCorner, hiddenCorner, plantCorner), "front_resource_11.png");
        PlayableCardBackside card11Backside = new PlayableCardBackside(CardItem.PLANT,
                new CardCorners(emptyCorner, emptyCorner, emptyCorner, emptyCorner),
                "back_resource_plant.png",
                new CardItem[]{plantResource}
        );

        PlayableCardFrontside card12Frontside = new PlayableCardFrontside(CardItem.PLANT,
                new CardCorners(plantCorner, plantCorner, emptyCorner, hiddenCorner), "front_resource_12.png");
        PlayableCardBackside card12Backside = new PlayableCardBackside(CardItem.PLANT,
                new CardCorners(emptyCorner, emptyCorner, emptyCorner, emptyCorner),
                "back_resource_plant.png",
                new CardItem[]{plantResource}
        );

        PlayableCardFrontside card13Frontside = new PlayableCardFrontside(CardItem.PLANT,
                new CardCorners(emptyCorner, hiddenCorner, plantCorner, plantCorner), "front_resource_13.png");
        PlayableCardBackside card13Backside = new PlayableCardBackside(CardItem.PLANT,
                new CardCorners(emptyCorner, emptyCorner, emptyCorner, emptyCorner),
                "back_resource_plant.png",
                new CardItem[]{plantResource}
        );

        PlayableCardFrontside card14Frontside = new PlayableCardFrontside(CardItem.PLANT,
                new CardCorners(hiddenCorner, plantCorner, plantCorner, emptyCorner), "front_resource_14.png");
        PlayableCardBackside card14Backside = new PlayableCardBackside(CardItem.PLANT,
                new CardCorners(emptyCorner, emptyCorner, emptyCorner, emptyCorner),
                "back_resource_plant.png",
                new CardItem[]{plantResource}
        );

        PlayableCardFrontside card15Frontside = new PlayableCardFrontside(CardItem.PLANT,
                new CardCorners(hiddenCorner, insectCorner, plantCorner, quillCorner), "front_resource_15.png");
        PlayableCardBackside card15Backside = new PlayableCardBackside(CardItem.PLANT,
                new CardCorners(emptyCorner, emptyCorner, emptyCorner, emptyCorner),
                "back_resource_plant.png",
                new CardItem[]{plantResource}
        );

        PlayableCardFrontside card16Frontside = new PlayableCardFrontside(CardItem.PLANT,
                new CardCorners(fungiCorner, plantCorner, inkwellCorner, hiddenCorner), "front_resource_16.png");
        PlayableCardBackside card16Backside = new PlayableCardBackside(CardItem.PLANT,
                new CardCorners(emptyCorner, emptyCorner, emptyCorner, emptyCorner),
                "back_resource_plant.png",
                new CardItem[]{plantResource}
        );

        PlayableCardFrontside card17Frontside = new PlayableCardFrontside(CardItem.PLANT,
                new CardCorners(manuscriptCorner, hiddenCorner, animalCorner, plantCorner), "front_resource_17.png");
        PlayableCardBackside card17Backside = new PlayableCardBackside(CardItem.PLANT,
                new CardCorners(emptyCorner, emptyCorner, emptyCorner, emptyCorner),
                "back_resource_plant.png",
                new CardItem[]{plantResource}
        );

        PlayableCardFrontside card18Frontside = new PlayableGoldCardFrontside(CardItem.PLANT,
                new CardCorners(emptyCorner, emptyCorner, hiddenCorner, plantCorner), "front_resource_18.png", 1);
        PlayableCardBackside card18Backside = new PlayableCardBackside(CardItem.PLANT,
                new CardCorners(emptyCorner, emptyCorner, emptyCorner, emptyCorner),
                "back_resource_plant.png",
                new CardItem[]{plantResource}
        );

        PlayableCardFrontside card19Frontside = new PlayableGoldCardFrontside(CardItem.PLANT,
                new CardCorners(emptyCorner, emptyCorner, plantCorner, hiddenCorner), "front_resource_19.png", 1);
        PlayableCardBackside card19Backside = new PlayableCardBackside(CardItem.PLANT,
                new CardCorners(emptyCorner, emptyCorner, emptyCorner, emptyCorner),
                "back_resource_plant.png",
                new CardItem[]{plantResource}
        );

        PlayableCardFrontside card20Frontside = new PlayableGoldCardFrontside(CardItem.PLANT,
                new CardCorners(hiddenCorner, plantCorner, emptyCorner, emptyCorner), "front_resource_20.png", 1);
        PlayableCardBackside card20Backside = new PlayableCardBackside(CardItem.PLANT,
                new CardCorners(emptyCorner, emptyCorner, emptyCorner, emptyCorner),
                "back_resource_plant.png",
                new CardItem[]{plantResource}
        );

        PlayableCardFrontside card21Frontside = new PlayableCardFrontside(CardItem.ANIMAL,
                new CardCorners(animalCorner, animalCorner, hiddenCorner, emptyCorner), "front_resource_21.png");
        PlayableCardBackside card21Backside = new PlayableCardBackside(CardItem.ANIMAL,
                new CardCorners(emptyCorner, emptyCorner, emptyCorner, emptyCorner),
                "back_resource_animal.png",
                new CardItem[]{animalResource}
        );

        PlayableCardFrontside card22Frontside = new PlayableCardFrontside(CardItem.ANIMAL,
                new CardCorners(hiddenCorner, emptyCorner, animalCorner, animalCorner), "front_resource_22.png");
        PlayableCardBackside card22Backside = new PlayableCardBackside(CardItem.ANIMAL,
                new CardCorners(emptyCorner, emptyCorner, emptyCorner, emptyCorner),
                "back_resource_animal.png",
                new CardItem[]{animalResource}
        );

        PlayableCardFrontside card23Frontside = new PlayableCardFrontside(CardItem.ANIMAL,
                new CardCorners(animalCorner, hiddenCorner, emptyCorner, animalCorner), "front_resource_23.png");
        PlayableCardBackside card23Backside = new PlayableCardBackside(CardItem.ANIMAL,
                new CardCorners(emptyCorner, emptyCorner, emptyCorner, emptyCorner),
                "back_resource_animal.png",
                new CardItem[]{animalResource}
        );

        PlayableCardFrontside card24Frontside = new PlayableCardFrontside(CardItem.ANIMAL,
                new CardCorners(emptyCorner, animalCorner, animalCorner, hiddenCorner), "front_resource_24.png");
        PlayableCardBackside card24Backside = new PlayableCardBackside(CardItem.ANIMAL,
                new CardCorners(emptyCorner, emptyCorner, emptyCorner, emptyCorner),
                "back_resource_animal.png",
                new CardItem[]{animalResource}
        );

        PlayableCardFrontside card25Frontside = new PlayableCardFrontside(CardItem.ANIMAL,
                new CardCorners(emptyCorner, insectCorner, animalCorner, inkwellCorner), "front_resource_25.png");
        PlayableCardBackside card25Backside = new PlayableCardBackside(CardItem.ANIMAL,
                new CardCorners(emptyCorner, emptyCorner, emptyCorner, emptyCorner),
                "back_resource_animal.png",
                new CardItem[]{animalResource}
        );

        PlayableCardFrontside card26Frontside = new PlayableCardFrontside(CardItem.ANIMAL,
                new CardCorners(plantCorner, animalCorner, manuscriptCorner, hiddenCorner), "front_resource_26.png");
        PlayableCardBackside card26Backside = new PlayableCardBackside(CardItem.ANIMAL,
                new CardCorners(emptyCorner, emptyCorner, emptyCorner, emptyCorner),
                "back_resource_animal.png",
                new CardItem[]{animalResource}
        );

        PlayableCardFrontside card27Frontside = new PlayableCardFrontside(CardItem.ANIMAL,
                new CardCorners(quillCorner, hiddenCorner, fungiCorner, animalCorner), "front_resource_27.png");
        PlayableCardBackside card27Backside = new PlayableCardBackside(CardItem.ANIMAL,
                new CardCorners(emptyCorner, emptyCorner, emptyCorner, emptyCorner),
                "back_resource_animal.png",
                new CardItem[]{animalResource}
        );

        PlayableCardFrontside card28Frontside = new PlayableGoldCardFrontside(CardItem.ANIMAL,
                new CardCorners(hiddenCorner, emptyCorner, emptyCorner, animalCorner), "front_resource_28.png", 1);
        PlayableCardBackside card28Backside = new PlayableCardBackside(CardItem.ANIMAL,
                new CardCorners(emptyCorner, emptyCorner, emptyCorner, emptyCorner),
                "back_resource_animal.png",
                new CardItem[]{animalResource}
        );

        PlayableCardFrontside card29Frontside = new PlayableGoldCardFrontside(CardItem.ANIMAL,
                new CardCorners(emptyCorner, hiddenCorner, animalCorner, emptyCorner), "front_resource_29.png", 1);
        PlayableCardBackside card29Backside = new PlayableCardBackside(CardItem.ANIMAL,
                new CardCorners(emptyCorner, emptyCorner, emptyCorner, emptyCorner),
                "back_resource_animal.png",
                new CardItem[]{animalResource}
        );

        PlayableCardFrontside card30Frontside = new PlayableGoldCardFrontside(CardItem.ANIMAL,
                new CardCorners(emptyCorner, animalCorner, hiddenCorner, emptyCorner), "front_resource_30.png", 1);
        PlayableCardBackside card30Backside = new PlayableCardBackside(CardItem.ANIMAL,
                new CardCorners(emptyCorner, emptyCorner, emptyCorner, emptyCorner),
                "back_resource_animal.png",
                new CardItem[]{animalResource}
        );

        PlayableCardFrontside card31Frontside = new PlayableCardFrontside(CardItem.INSECT,
                new CardCorners(insectCorner, insectCorner, hiddenCorner, emptyCorner), "front_resource_31.png");
        PlayableCardBackside card31Backside = new PlayableCardBackside(CardItem.INSECT,
                new CardCorners(emptyCorner, emptyCorner, emptyCorner, emptyCorner),
                "back_resource_insect.png",
                new CardItem[]{insectResource}
        );

        PlayableCardFrontside card32Frontside = new PlayableCardFrontside(CardItem.INSECT,
                new CardCorners(hiddenCorner, emptyCorner, insectCorner, insectCorner), "front_resource_32.png");
        PlayableCardBackside card32Backside = new PlayableCardBackside(CardItem.INSECT,
                new CardCorners(emptyCorner, emptyCorner, emptyCorner, emptyCorner),
                "back_resource_insect.png",
                new CardItem[]{insectResource}
        );

        PlayableCardFrontside card33Frontside = new PlayableCardFrontside(CardItem.INSECT,
                new CardCorners(insectCorner, hiddenCorner, emptyCorner, insectCorner), "front_resource_33.png");
        PlayableCardBackside card33Backside = new PlayableCardBackside(CardItem.INSECT,
                new CardCorners(emptyCorner, emptyCorner, emptyCorner, emptyCorner),
                "back_resource_insect.png",
                new CardItem[]{insectResource}
        );

        PlayableCardFrontside card34Frontside = new PlayableCardFrontside(CardItem.INSECT,
                new CardCorners(emptyCorner, insectCorner, insectCorner, hiddenCorner), "front_resource_34.png");
        PlayableCardBackside card34Backside = new PlayableCardBackside(CardItem.INSECT,
                new CardCorners(emptyCorner, emptyCorner, emptyCorner, emptyCorner),
                "back_resource_insect.png",
                new CardItem[]{insectResource}
        );

        PlayableCardFrontside card35Frontside = new PlayableCardFrontside(CardItem.INSECT,
                new CardCorners(hiddenCorner, quillCorner, insectCorner, animalCorner), "front_resource_35.png");
        PlayableCardBackside card35Backside = new PlayableCardBackside(CardItem.INSECT,
                new CardCorners(emptyCorner, emptyCorner, emptyCorner, emptyCorner),
                "back_resource_insect.png",
                new CardItem[]{insectResource}
        );

        PlayableCardFrontside card36Frontside = new PlayableCardFrontside(CardItem.INSECT,
                new CardCorners(manuscriptCorner, insectCorner, fungiCorner, hiddenCorner), "front_resource_36.png");
        PlayableCardBackside card36Backside = new PlayableCardBackside(CardItem.INSECT,
                new CardCorners(emptyCorner, emptyCorner, emptyCorner, emptyCorner),
                "back_resource_insect.png",
                new CardItem[]{insectResource}
        );

        PlayableCardFrontside card37Frontside = new PlayableCardFrontside(CardItem.INSECT,
                new CardCorners(insectCorner, plantCorner, hiddenCorner, inkwellCorner), "front_resource_37.png");
        PlayableCardBackside card37Backside = new PlayableCardBackside(CardItem.INSECT,
                new CardCorners(emptyCorner, emptyCorner, emptyCorner, emptyCorner),
                "back_resource_insect.png",
                new CardItem[]{insectResource}
        );

        PlayableCardFrontside card38Frontside = new PlayableGoldCardFrontside(CardItem.INSECT,
                new CardCorners(insectCorner, hiddenCorner, emptyCorner, emptyCorner), "front_resource_38.png", 1);
        PlayableCardBackside card38Backside = new PlayableCardBackside(CardItem.INSECT,
                new CardCorners(emptyCorner, emptyCorner, emptyCorner, emptyCorner),
                "back_resource_insect.png",
                new CardItem[]{insectResource}
        );

        PlayableCardFrontside card39Frontside = new PlayableGoldCardFrontside(CardItem.INSECT,
                new CardCorners(emptyCorner, emptyCorner, insectCorner, hiddenCorner), "front_resource_39.png", 1);
        PlayableCardBackside card39Backside = new PlayableCardBackside(CardItem.INSECT,
                new CardCorners(emptyCorner, emptyCorner, emptyCorner, emptyCorner),
                "back_resource_insect.png",
                new CardItem[]{insectResource}
        );

        PlayableCardFrontside card40Frontside = new PlayableGoldCardFrontside(CardItem.INSECT,
                new CardCorners(hiddenCorner, insectCorner, emptyCorner, emptyCorner), "front_resource_40.png", 1);
        PlayableCardBackside card40Backside = new PlayableCardBackside(CardItem.INSECT,
                new CardCorners(emptyCorner, emptyCorner, emptyCorner, emptyCorner),
                "back_resource_insect.png",
                new CardItem[]{insectResource}
        );

        return new ArrayList<>(List.of(new ResourceCard(CardItem.FUNGI, card01Frontside, card01Backside),
                new ResourceCard(CardItem.FUNGI, card02Frontside, card02Backside),
                new ResourceCard(CardItem.FUNGI, card03Frontside, card03Backside),
                new ResourceCard(CardItem.FUNGI, card04Frontside, card04Backside),
                new ResourceCard(CardItem.FUNGI, card05Frontside, card05Backside),
                new ResourceCard(CardItem.FUNGI, card06Frontside, card06Backside),
                new ResourceCard(CardItem.FUNGI, card07Frontside, card07Backside),
                new ResourceCard(CardItem.FUNGI, card08Frontside, card08Backside),
                new ResourceCard(CardItem.FUNGI, card09Frontside, card09Backside),
                new ResourceCard(CardItem.FUNGI, card10Frontside, card10Backside),
                new ResourceCard(CardItem.PLANT, card11Frontside, card11Backside),
                new ResourceCard(CardItem.PLANT, card12Frontside, card12Backside),
                new ResourceCard(CardItem.PLANT, card13Frontside, card13Backside),
                new ResourceCard(CardItem.PLANT, card14Frontside, card14Backside),
                new ResourceCard(CardItem.PLANT, card15Frontside, card15Backside),
                new ResourceCard(CardItem.PLANT, card16Frontside, card16Backside),
                new ResourceCard(CardItem.PLANT, card17Frontside, card17Backside),
                new ResourceCard(CardItem.PLANT, card18Frontside, card18Backside),
                new ResourceCard(CardItem.PLANT, card19Frontside, card19Backside),
                new ResourceCard(CardItem.PLANT, card20Frontside, card20Backside),
                new ResourceCard(CardItem.ANIMAL, card21Frontside, card21Backside),
                new ResourceCard(CardItem.ANIMAL, card22Frontside, card22Backside),
                new ResourceCard(CardItem.ANIMAL, card23Frontside, card23Backside),
                new ResourceCard(CardItem.ANIMAL, card24Frontside, card24Backside),
                new ResourceCard(CardItem.ANIMAL, card25Frontside, card25Backside),
                new ResourceCard(CardItem.ANIMAL, card26Frontside, card26Backside),
                new ResourceCard(CardItem.ANIMAL, card27Frontside, card27Backside),
                new ResourceCard(CardItem.ANIMAL, card28Frontside, card28Backside),
                new ResourceCard(CardItem.ANIMAL, card29Frontside, card29Backside),
                new ResourceCard(CardItem.ANIMAL, card30Frontside, card30Backside),
                new ResourceCard(CardItem.INSECT, card31Frontside, card31Backside),
                new ResourceCard(CardItem.INSECT, card32Frontside, card32Backside),
                new ResourceCard(CardItem.INSECT, card33Frontside, card33Backside),
                new ResourceCard(CardItem.INSECT, card34Frontside, card34Backside),
                new ResourceCard(CardItem.INSECT, card35Frontside, card35Backside),
                new ResourceCard(CardItem.INSECT, card36Frontside, card36Backside),
                new ResourceCard(CardItem.INSECT, card37Frontside, card37Backside),
                new ResourceCard(CardItem.INSECT, card38Frontside, card38Backside),
                new ResourceCard(CardItem.INSECT, card39Frontside, card39Backside),
                new ResourceCard(CardItem.INSECT, card40Frontside, card40Backside)));
    }

    public static ArrayList<GoldCard> generateGoldCards() {
        // Fungi
        GameItemsCollection card41RequiredResources = new GameItemsCollection(1, 2, 0, 0);
        PlayableCardFrontside card41Frontside = new PlayableGoldCardFrontside(CardItem.FUNGI,
                new CardCorners(hiddenCorner, emptyCorner, quillCorner, emptyCorner),
                "front_gold_1.png",
                1,
                card41RequiredResources,
                new ItemsCardPointsCondition(new GameItemsCollection(0, 0, 0, 0, 0, 0, 1))
        );
        PlayableCardBackside card41Backside = new PlayableCardBackside(CardItem.FUNGI,
                new CardCorners(emptyCorner, emptyCorner, emptyCorner, emptyCorner),
                "back_gold_fungi.png",
                new CardItem[]{fungiResource});

        GameItemsCollection card42RequiredResources = new GameItemsCollection(0, 2, 0, 1);
        PlayableCardFrontside card42Frontside = new PlayableGoldCardFrontside(CardItem.FUNGI,
                new CardCorners(emptyCorner, inkwellCorner, emptyCorner, hiddenCorner),
                "front_gold_2.png",
                1,
                card42RequiredResources,
                new ItemsCardPointsCondition(new GameItemsCollection(0, 0, 0, 0, 1, 0, 0))
        );
        PlayableCardBackside card42Backside = new PlayableCardBackside(CardItem.FUNGI,
                new CardCorners(emptyCorner, emptyCorner, emptyCorner, emptyCorner),
                "back_gold_fungi.png",
                new CardItem[]{fungiResource});

        GameItemsCollection card43RequiredResources = new GameItemsCollection(0, 2, 1, 0);
        PlayableCardFrontside card43Frontside = new PlayableGoldCardFrontside(CardItem.FUNGI,
                new CardCorners(manuscriptCorner, emptyCorner, hiddenCorner, emptyCorner),
                "front_gold_3.png",
                1,
                card43RequiredResources,
                new ItemsCardPointsCondition(new GameItemsCollection(0, 0, 0, 0, 0, 1, 0))
        );
        PlayableCardBackside card43Backside = new PlayableCardBackside(CardItem.FUNGI,
                new CardCorners(emptyCorner, emptyCorner, emptyCorner, emptyCorner),
                "back_gold_fungi.png",
                new CardItem[]{fungiResource});

        GameItemsCollection card44RequiredResources = new GameItemsCollection(1, 3, 0, 0);
        PlayableCardFrontside card44Frontside = new PlayableGoldCardFrontside(CardItem.FUNGI,
                new CardCorners(emptyCorner, emptyCorner, emptyCorner, hiddenCorner),
                "front_gold_4.png",
                2,
                card44RequiredResources,
                new CornersCoveredCardPointsCondition()
        );
        PlayableCardBackside card44Backside = new PlayableCardBackside(CardItem.FUNGI,
                new CardCorners(emptyCorner, emptyCorner, emptyCorner, emptyCorner),
                "back_gold_fungi.png",
                new CardItem[]{fungiResource});

        GameItemsCollection card45RequiredResources = new GameItemsCollection(0, 3, 0, 1);
        PlayableCardFrontside card45Frontside = new PlayableGoldCardFrontside(CardItem.FUNGI,
                new CardCorners(emptyCorner, emptyCorner, hiddenCorner, emptyCorner),
                "front_gold_5.png",
                2,
                card45RequiredResources,
                new CornersCoveredCardPointsCondition()
        );
        PlayableCardBackside card45Backside = new PlayableCardBackside(CardItem.FUNGI,
                new CardCorners(emptyCorner, emptyCorner, emptyCorner, emptyCorner),
                "back_gold_fungi.png",
                new CardItem[]{fungiResource});

        GameItemsCollection card46RequiredResources = new GameItemsCollection(0, 3, 1, 0);
        PlayableCardFrontside card46Frontside = new PlayableGoldCardFrontside(CardItem.FUNGI,
                new CardCorners(emptyCorner, hiddenCorner, emptyCorner, emptyCorner),
                "front_gold_6.png",
                2,
                card46RequiredResources,
                new CornersCoveredCardPointsCondition()
        );
        PlayableCardBackside card46Backside = new PlayableCardBackside(CardItem.FUNGI,
                new CardCorners(emptyCorner, emptyCorner, emptyCorner, emptyCorner),
                "back_gold_fungi.png",
                new CardItem[]{fungiResource});

        GameItemsCollection card47RequiredResources = new GameItemsCollection(0, 3, 0, 0);
        PlayableCardFrontside card47Frontside = new PlayableGoldCardFrontside(CardItem.FUNGI,
                new CardCorners(emptyCorner, hiddenCorner, hiddenCorner, inkwellCorner),
                "front_gold_7.png",
                3,
                card47RequiredResources
        );
        PlayableCardBackside card47Backside = new PlayableCardBackside(CardItem.FUNGI,
                new CardCorners(emptyCorner, emptyCorner, emptyCorner, emptyCorner),
                "back_gold_fungi.png",
                new CardItem[]{fungiResource});

        GameItemsCollection card48RequiredResources = new GameItemsCollection(0, 3, 0, 0);
        PlayableCardFrontside card48Frontside = new PlayableGoldCardFrontside(CardItem.FUNGI,
                new CardCorners(quillCorner, emptyCorner, hiddenCorner, hiddenCorner),
                "front_gold_8.png",
                3,
                card48RequiredResources
        );
        PlayableCardBackside card48Backside = new PlayableCardBackside(CardItem.FUNGI,
                new CardCorners(emptyCorner, emptyCorner, emptyCorner, emptyCorner),
                "back_gold_fungi.png",
                new CardItem[]{fungiResource});

        GameItemsCollection card49RequiredResources = new GameItemsCollection(0, 3, 0, 0);
        PlayableCardFrontside card49Frontside = new PlayableGoldCardFrontside(CardItem.FUNGI,
                new CardCorners(hiddenCorner, manuscriptCorner, emptyCorner, hiddenCorner),
                "front_gold_9.png",
                3,
                card49RequiredResources
        );
        PlayableCardBackside card49Backside = new PlayableCardBackside(CardItem.FUNGI,
                new CardCorners(emptyCorner, emptyCorner, emptyCorner, emptyCorner),
                "back_gold_fungi.png",
                new CardItem[]{fungiResource});

        GameItemsCollection card50RequiredResources = new GameItemsCollection(0, 5, 0, 0);
        PlayableCardFrontside card50Frontside = new PlayableGoldCardFrontside(CardItem.FUNGI,
                new CardCorners(emptyCorner, hiddenCorner, hiddenCorner, emptyCorner),
                "front_gold_10.png",
                5,
                card50RequiredResources
        );
        PlayableCardBackside card50Backside = new PlayableCardBackside(CardItem.FUNGI,
                new CardCorners(emptyCorner, emptyCorner, emptyCorner, emptyCorner),
                "back_gold_fungi.png",
                new CardItem[]{fungiResource}
        );

        // Plant
        GameItemsCollection card51RequiredResources = new GameItemsCollection(0, 0, 1, 2);
        PlayableCardFrontside card51Frontside = new PlayableGoldCardFrontside(CardItem.PLANT,
                new CardCorners(quillCorner, emptyCorner, hiddenCorner, emptyCorner),
                "front_gold_11.png",
                1,
                card51RequiredResources,
                new ItemsCardPointsCondition(new GameItemsCollection(0, 0, 0, 0, 0, 0, 1))
        );
        PlayableCardBackside card51Backside = new PlayableCardBackside(CardItem.PLANT,
                new CardCorners(emptyCorner, emptyCorner, emptyCorner, emptyCorner),
                "back_gold_plant.png",
                new CardItem[]{plantResource}
        );

        GameItemsCollection card52RequiredResources = new GameItemsCollection(0, 1, 2, 0);
        PlayableCardFrontside card52Frontside = new PlayableGoldCardFrontside(CardItem.PLANT,
                new CardCorners(emptyCorner, manuscriptCorner, emptyCorner, hiddenCorner),
                "front_gold_12.png",
                1,
                card52RequiredResources,
                new ItemsCardPointsCondition(new GameItemsCollection(0, 0, 0, 0, 0, 1, 0))
        );
        PlayableCardBackside card52Backside = new PlayableCardBackside(CardItem.PLANT,
                new CardCorners(emptyCorner, emptyCorner, emptyCorner, emptyCorner),
                "back_gold_plant.png",
                new CardItem[]{plantResource}
        );

        GameItemsCollection card53RequiredResources = new GameItemsCollection(1, 0, 0, 2);
        PlayableCardFrontside card53Frontside = new PlayableGoldCardFrontside(CardItem.PLANT,
                new CardCorners(emptyCorner, hiddenCorner, emptyCorner, inkwellCorner),
                "front_gold_13.png",
                1,
                card53RequiredResources,
                new ItemsCardPointsCondition(new GameItemsCollection(0, 0, 0, 0, 1, 0, 0))
        );
        PlayableCardBackside card53Backside = new PlayableCardBackside(CardItem.PLANT,
                new CardCorners(emptyCorner, emptyCorner, emptyCorner, emptyCorner),
                "back_gold_plant.png",
                new CardItem[]{plantResource}
        );

        GameItemsCollection card54RequiredResources = new GameItemsCollection(0, 0, 1, 3);
        PlayableCardFrontside card54Frontside = new PlayableGoldCardFrontside(CardItem.PLANT,
                new CardCorners(hiddenCorner, emptyCorner, emptyCorner, emptyCorner),
                "front_gold_14.png",
                2,
                card54RequiredResources,
                new CornersCoveredCardPointsCondition()
        );
        PlayableCardBackside card54Backside = new PlayableCardBackside(CardItem.PLANT,
                new CardCorners(emptyCorner, emptyCorner, emptyCorner, emptyCorner),
                "back_gold_plant.png",
                new CardItem[]{plantResource}
        );

        GameItemsCollection card55RequiredResources = new GameItemsCollection(1, 0, 0, 3);
        PlayableCardFrontside card55Frontside = new PlayableGoldCardFrontside(CardItem.PLANT,
                new CardCorners(emptyCorner, emptyCorner, hiddenCorner, emptyCorner),
                "front_gold_15.png",
                2,
                card55RequiredResources,
                new CornersCoveredCardPointsCondition()
        );
        PlayableCardBackside card55Backside = new PlayableCardBackside(CardItem.PLANT,
                new CardCorners(emptyCorner, emptyCorner, emptyCorner, emptyCorner),
                "back_gold_plant.png",
                new CardItem[]{plantResource}
        );

        GameItemsCollection card56RequiredResources = new GameItemsCollection(0, 1, 0, 3);
        PlayableCardFrontside card56Frontside = new PlayableGoldCardFrontside(CardItem.PLANT,
                new CardCorners(emptyCorner, hiddenCorner, emptyCorner, emptyCorner),
                "front_gold_16.png",
                2,
                card56RequiredResources,
                new CornersCoveredCardPointsCondition()
        );
        PlayableCardBackside card56Backside = new PlayableCardBackside(CardItem.PLANT,
                new CardCorners(emptyCorner, emptyCorner, emptyCorner, emptyCorner),
                "back_gold_plant.png",
                new CardItem[]{plantResource}
        );

        GameItemsCollection card57RequiredResources = new GameItemsCollection(0, 0, 0, 3);
        PlayableCardFrontside card57Frontside = new PlayableGoldCardFrontside(CardItem.PLANT,
                new CardCorners(emptyCorner, hiddenCorner, hiddenCorner, quillCorner),
                "front_gold_17.png",
                3,
                card57RequiredResources
        );
        PlayableCardBackside card57Backside = new PlayableCardBackside(CardItem.PLANT,
                new CardCorners(emptyCorner, emptyCorner, emptyCorner, emptyCorner),
                "back_gold_plant.png",
                new CardItem[]{plantResource}
        );

        GameItemsCollection card58RequiredResources = new GameItemsCollection(0, 0, 0, 3);
        PlayableCardFrontside card58Frontside = new PlayableGoldCardFrontside(CardItem.PLANT,
                new CardCorners(manuscriptCorner, emptyCorner, hiddenCorner, hiddenCorner),
                "front_gold_18.png",
                3,
                card58RequiredResources
        );
        PlayableCardBackside card58Backside = new PlayableCardBackside(CardItem.PLANT,
                new CardCorners(emptyCorner, emptyCorner, emptyCorner, emptyCorner),
                "back_gold_plant.png",
                new CardItem[]{plantResource}
        );

        GameItemsCollection card59RequiredResources = new GameItemsCollection(0, 0, 0, 3);
        PlayableCardFrontside card59Frontside = new PlayableGoldCardFrontside(CardItem.PLANT,
                new CardCorners(hiddenCorner, inkwellCorner, emptyCorner, hiddenCorner),
                "front_gold_19.png",
                3,
                card59RequiredResources
        );
        PlayableCardBackside card59Backside = new PlayableCardBackside(CardItem.PLANT,
                new CardCorners(emptyCorner, emptyCorner, emptyCorner, emptyCorner),
                "back_gold_plant.png",
                new CardItem[]{plantResource}
        );

        GameItemsCollection card60RequiredResources = new GameItemsCollection(0, 0, 0, 5);
        PlayableCardFrontside card60Frontside = new PlayableGoldCardFrontside(CardItem.PLANT,
                new CardCorners(emptyCorner, hiddenCorner, hiddenCorner, emptyCorner),
                "front_gold_20.png",
                5,
                card60RequiredResources
        );
        PlayableCardBackside card60Backside = new PlayableCardBackside(CardItem.PLANT,
                new CardCorners(emptyCorner, emptyCorner, emptyCorner, emptyCorner),
                "back_gold_plant.png",
                new CardItem[]{plantResource}
        );

        // Animal
        GameItemsCollection card61RequiredResources = new GameItemsCollection(2, 0, 1, 0);
        PlayableCardFrontside card61Frontside = new PlayableGoldCardFrontside(CardItem.ANIMAL,
                new CardCorners(inkwellCorner, emptyCorner, hiddenCorner, emptyCorner),
                "front_gold_21.png",
                1,
                card61RequiredResources,
                new ItemsCardPointsCondition(new GameItemsCollection(0, 0, 0, 0, 1, 0, 0))
        );
        PlayableCardBackside card61Backside = new PlayableCardBackside(CardItem.ANIMAL,
                new CardCorners(emptyCorner, emptyCorner, emptyCorner, emptyCorner),
                "back_gold_animal.png",
                new CardItem[]{animalResource}
        );

        GameItemsCollection card62RequiredResources = new GameItemsCollection(2, 0, 0, 1);
        PlayableCardFrontside card62Frontside = new PlayableGoldCardFrontside(CardItem.ANIMAL,
                new CardCorners(hiddenCorner, emptyCorner, manuscriptCorner, emptyCorner),
                "front_gold_22.png",
                1,
                card62RequiredResources,
                new ItemsCardPointsCondition(new GameItemsCollection(0, 0, 0, 0, 0, 1, 0))
        );
        PlayableCardBackside card62Backside = new PlayableCardBackside(CardItem.ANIMAL,
                new CardCorners(emptyCorner, emptyCorner, emptyCorner, emptyCorner),
                "back_gold_animal.png",
                new CardItem[]{animalResource}
        );

        GameItemsCollection card63RequiredResources = new GameItemsCollection(2, 1, 0, 0);
        PlayableCardFrontside card63Frontside = new PlayableGoldCardFrontside(CardItem.ANIMAL,
                new CardCorners(emptyCorner, hiddenCorner, emptyCorner, quillCorner),
                "front_gold_23.png",
                1,
                card63RequiredResources,
                new ItemsCardPointsCondition(new GameItemsCollection(0, 0, 0, 0, 0, 0, 1))
        );
        PlayableCardBackside card63Backside = new PlayableCardBackside(CardItem.ANIMAL,
                new CardCorners(emptyCorner, emptyCorner, emptyCorner, emptyCorner),
                "back_gold_animal.png",
                new CardItem[]{animalResource}
        );

        GameItemsCollection card64RequiredResources = new GameItemsCollection(3, 0, 1, 0);
        PlayableCardFrontside card64Frontside = new PlayableGoldCardFrontside(CardItem.ANIMAL,
                new CardCorners(emptyCorner, emptyCorner, emptyCorner, hiddenCorner),
                "front_gold_24.png",
                2,
                card64RequiredResources,
                new CornersCoveredCardPointsCondition()
        );
        PlayableCardBackside card64Backside = new PlayableCardBackside(CardItem.ANIMAL,
                new CardCorners(emptyCorner, emptyCorner, emptyCorner, emptyCorner),
                "back_gold_animal.png",
                new CardItem[]{animalResource}
        );

        GameItemsCollection card65RequiredResources = new GameItemsCollection(3, 1, 0, 0);
        PlayableCardFrontside card65Frontside = new PlayableGoldCardFrontside(CardItem.ANIMAL,
                new CardCorners(emptyCorner, hiddenCorner, emptyCorner, emptyCorner),
                "front_gold_25.png",
                2,
                card65RequiredResources,
                new CornersCoveredCardPointsCondition()
        );
        PlayableCardBackside card65Backside = new PlayableCardBackside(CardItem.ANIMAL,
                new CardCorners(emptyCorner, emptyCorner, emptyCorner, emptyCorner),
                "back_gold_animal.png",
                new CardItem[]{animalResource}
        );

        GameItemsCollection card66RequiredResources = new GameItemsCollection(3, 0, 0, 1);
        PlayableCardFrontside card66Frontside = new PlayableGoldCardFrontside(CardItem.ANIMAL,
                new CardCorners(hiddenCorner, emptyCorner, emptyCorner, emptyCorner),
                "front_gold_26.png",
                2,
                card66RequiredResources,
                new CornersCoveredCardPointsCondition()
        );
        PlayableCardBackside card66Backside = new PlayableCardBackside(CardItem.ANIMAL,
                new CardCorners(emptyCorner, emptyCorner, emptyCorner, emptyCorner),
                "back_gold_animal.png",
                new CardItem[]{animalResource}
        );

        GameItemsCollection card67RequiredResources = new GameItemsCollection(3, 0, 0, 0);
        PlayableCardFrontside card67Frontside = new PlayableGoldCardFrontside(CardItem.ANIMAL,
                new CardCorners(emptyCorner, hiddenCorner, hiddenCorner, manuscriptCorner),
                "front_gold_27.png",
                3,
                card67RequiredResources
        );
        PlayableCardBackside card67Backside = new PlayableCardBackside(CardItem.ANIMAL,
                new CardCorners(emptyCorner, emptyCorner, emptyCorner, emptyCorner),
                "back_gold_animal.png",
                new CardItem[]{animalResource}
        );

        GameItemsCollection card68RequiredResources = new GameItemsCollection(3, 0, 0, 0);
        PlayableCardFrontside card68Frontside = new PlayableGoldCardFrontside(CardItem.ANIMAL,
                new CardCorners(emptyCorner, inkwellCorner, hiddenCorner, hiddenCorner),
                "front_gold_28.png",
                3,
                card68RequiredResources
        );
        PlayableCardBackside card68Backside = new PlayableCardBackside(CardItem.ANIMAL,
                new CardCorners(emptyCorner, emptyCorner, emptyCorner, emptyCorner),
                "back_gold_animal.png",
                new CardItem[]{animalResource}
        );

        GameItemsCollection card69RequiredResources = new GameItemsCollection(3, 0, 0, 0);
        PlayableCardFrontside card69Frontside = new PlayableGoldCardFrontside(CardItem.ANIMAL,
                new CardCorners(hiddenCorner, emptyCorner, quillCorner, hiddenCorner),
                "front_gold_29.png",
                3,
                card69RequiredResources
        );
        PlayableCardBackside card69Backside = new PlayableCardBackside(CardItem.ANIMAL,
                new CardCorners(emptyCorner, emptyCorner, emptyCorner, emptyCorner),
                "back_gold_animal.png",
                new CardItem[]{animalResource}
        );

        GameItemsCollection card70RequiredResources = new GameItemsCollection(5, 0, 0, 0);
        PlayableCardFrontside card70Frontside = new PlayableGoldCardFrontside(CardItem.ANIMAL,
                new CardCorners(hiddenCorner, emptyCorner, emptyCorner, hiddenCorner),
                "front_gold_30.png",
                5,
                card70RequiredResources
        );
        PlayableCardBackside card70Backside = new PlayableCardBackside(CardItem.ANIMAL,
                new CardCorners(emptyCorner, emptyCorner, emptyCorner, emptyCorner),
                "back_gold_animal.png",
                new CardItem[]{animalResource}
        );

        // Insect
        GameItemsCollection card71RequiredResources = new GameItemsCollection(0, 0, 2, 1);
        PlayableCardFrontside card71Frontside = new PlayableGoldCardFrontside(CardItem.INSECT,
                new CardCorners(emptyCorner, quillCorner, emptyCorner, hiddenCorner),
                "front_gold_31.png",
                1,
                card71RequiredResources,
                new ItemsCardPointsCondition(new GameItemsCollection(0, 0, 0, 0, 0, 0, 1))
        );
        PlayableCardBackside card71Backside = new PlayableCardBackside(CardItem.INSECT,
                new CardCorners(emptyCorner, emptyCorner, emptyCorner, emptyCorner),
                "back_gold_insect.png",
                new CardItem[]{insectResource}
        );

        GameItemsCollection card72RequiredResources = new GameItemsCollection(1, 0, 2, 0);
        PlayableCardFrontside card72Frontside = new PlayableGoldCardFrontside(CardItem.INSECT,
                new CardCorners(emptyCorner, hiddenCorner, emptyCorner, manuscriptCorner),
                "front_gold_32.png",
                1,
                card72RequiredResources,
                new ItemsCardPointsCondition(new GameItemsCollection(0, 0, 0, 0, 0, 1, 0))
        );
        PlayableCardBackside card72Backside = new PlayableCardBackside(CardItem.INSECT,
                new CardCorners(emptyCorner, emptyCorner, emptyCorner, emptyCorner),
                "back_gold_insect.png",
                new CardItem[]{insectResource}
        );

        GameItemsCollection card73RequiredResources = new GameItemsCollection(0, 1, 2, 0);
        PlayableCardFrontside card73Frontside = new PlayableGoldCardFrontside(CardItem.INSECT,
                new CardCorners(hiddenCorner, emptyCorner, inkwellCorner, emptyCorner),
                "front_gold_33.png",
                1,
                card73RequiredResources,
                new ItemsCardPointsCondition(new GameItemsCollection(0, 0, 0, 0, 1, 0, 0))
        );
        PlayableCardBackside card73Backside = new PlayableCardBackside(CardItem.INSECT,
                new CardCorners(emptyCorner, emptyCorner, emptyCorner, emptyCorner),
                "back_gold_insect.png",
                new CardItem[]{insectResource}
        );

        GameItemsCollection card74RequiredResources = new GameItemsCollection(1, 0, 3, 0);
        PlayableCardFrontside card74Frontside = new PlayableGoldCardFrontside(CardItem.INSECT,
                new CardCorners(emptyCorner, emptyCorner, emptyCorner, hiddenCorner),
                "front_gold_34.png",
                2,
                card74RequiredResources,
                new CornersCoveredCardPointsCondition()
        );
        PlayableCardBackside card74Backside = new PlayableCardBackside(CardItem.INSECT,
                new CardCorners(emptyCorner, emptyCorner, emptyCorner, emptyCorner),
                "back_gold_insect.png",
                new CardItem[]{insectResource}
        );

        GameItemsCollection card75RequiredResources = new GameItemsCollection(0, 0, 3, 1);
        PlayableCardFrontside card75Frontside = new PlayableGoldCardFrontside(CardItem.INSECT,
                new CardCorners(emptyCorner, emptyCorner, hiddenCorner, emptyCorner),
                "front_gold_35.png",
                2,
                card75RequiredResources,
                new CornersCoveredCardPointsCondition()
        );
        PlayableCardBackside card75Backside = new PlayableCardBackside(CardItem.INSECT,
                new CardCorners(emptyCorner, emptyCorner, emptyCorner, emptyCorner),
                "back_gold_insect.png",
                new CardItem[]{insectResource}
        );

        GameItemsCollection card76RequiredResources = new GameItemsCollection(0, 1, 3, 0);
        PlayableCardFrontside card76Frontside = new PlayableGoldCardFrontside(CardItem.INSECT,
                new CardCorners(emptyCorner, hiddenCorner, emptyCorner, emptyCorner),
                "front_gold_36.png",
                2,
                card76RequiredResources,
                new CornersCoveredCardPointsCondition()
        );
        PlayableCardBackside card76Backside = new PlayableCardBackside(CardItem.INSECT,
                new CardCorners(emptyCorner, emptyCorner, emptyCorner, emptyCorner),
                "back_gold_insect.png",
                new CardItem[]{insectResource}
        );

        GameItemsCollection card77RequiredResources = new GameItemsCollection(0, 0, 3, 0);
        PlayableCardFrontside card77Frontside = new PlayableGoldCardFrontside(CardItem.INSECT,
                new CardCorners(inkwellCorner, hiddenCorner, hiddenCorner, emptyCorner),
                "front_gold_37.png",
                3,
                card77RequiredResources
        );
        PlayableCardBackside card77Backside = new PlayableCardBackside(CardItem.INSECT,
                new CardCorners(emptyCorner, emptyCorner, emptyCorner, emptyCorner),
                "back_gold_insect.png",
                new CardItem[]{insectResource}
        );

        GameItemsCollection card78RequiredResources = new GameItemsCollection(0, 0, 3, 0);
        PlayableCardFrontside card78Frontside = new PlayableGoldCardFrontside(CardItem.INSECT,
                new CardCorners(emptyCorner, manuscriptCorner, hiddenCorner, hiddenCorner),
                "front_gold_38.png",
                3,
                card78RequiredResources
        );
        PlayableCardBackside card78Backside = new PlayableCardBackside(CardItem.INSECT,
                new CardCorners(emptyCorner, emptyCorner, emptyCorner, emptyCorner),
                "back_gold_insect.png",
                new CardItem[]{insectResource}
        );

        GameItemsCollection card79RequiredResources = new GameItemsCollection(0, 0, 3, 0);
        PlayableCardFrontside card79Frontside = new PlayableGoldCardFrontside(CardItem.INSECT,
                new CardCorners(hiddenCorner, hiddenCorner, emptyCorner, quillCorner),
                "front_gold_39.png",
                3,
                card79RequiredResources
        );
        PlayableCardBackside card79Backside = new PlayableCardBackside(CardItem.INSECT,
                new CardCorners(emptyCorner, emptyCorner, emptyCorner, emptyCorner),
                "back_gold_insect.png",
                new CardItem[]{insectResource}
        );

        GameItemsCollection card80RequiredResources = new GameItemsCollection(0, 0, 5, 0);
        PlayableCardFrontside card80Frontside = new PlayableGoldCardFrontside(CardItem.INSECT,
                new CardCorners(emptyCorner, emptyCorner, hiddenCorner, hiddenCorner),
                "front_gold_40.png",
                5,
                card80RequiredResources
        );
        PlayableCardBackside card80Backside = new PlayableCardBackside(CardItem.INSECT,
                new CardCorners(emptyCorner, emptyCorner, emptyCorner, emptyCorner),
                "back_gold_insect.png",
                new CardItem[]{insectResource}
        );

        return new ArrayList<>(List.of(
                new GoldCard(card41Frontside, card41Backside),
                new GoldCard(card42Frontside, card42Backside),
                new GoldCard(card43Frontside, card43Backside),
                new GoldCard(card44Frontside, card44Backside),
                new GoldCard(card45Frontside, card45Backside),
                new GoldCard(card46Frontside, card46Backside),
                new GoldCard(card47Frontside, card47Backside),
                new GoldCard(card48Frontside, card48Backside),
                new GoldCard(card49Frontside, card49Backside),
                new GoldCard(card50Frontside, card50Backside),
                new GoldCard(card51Frontside, card51Backside),
                new GoldCard(card52Frontside, card52Backside),
                new GoldCard(card53Frontside, card53Backside),
                new GoldCard(card54Frontside, card54Backside),
                new GoldCard(card55Frontside, card55Backside),
                new GoldCard(card56Frontside, card56Backside),
                new GoldCard(card57Frontside, card57Backside),
                new GoldCard(card58Frontside, card58Backside),
                new GoldCard(card59Frontside, card59Backside),
                new GoldCard(card60Frontside, card60Backside),
                new GoldCard(card61Frontside, card61Backside),
                new GoldCard(card62Frontside, card62Backside),
                new GoldCard(card63Frontside, card63Backside),
                new GoldCard(card64Frontside, card64Backside),
                new GoldCard(card65Frontside, card65Backside),
                new GoldCard(card66Frontside, card66Backside),
                new GoldCard(card67Frontside, card67Backside),
                new GoldCard(card68Frontside, card68Backside),
                new GoldCard(card69Frontside, card69Backside),
                new GoldCard(card70Frontside, card70Backside),
                new GoldCard(card71Frontside, card71Backside),
                new GoldCard(card72Frontside, card72Backside),
                new GoldCard(card73Frontside, card73Backside),
                new GoldCard(card74Frontside, card74Backside),
                new GoldCard(card75Frontside, card75Backside),
                new GoldCard(card76Frontside, card76Backside),
                new GoldCard(card77Frontside, card77Backside),
                new GoldCard(card78Frontside, card78Backside),
                new GoldCard(card79Frontside, card79Backside),
                new GoldCard(card80Frontside, card80Backside)));
    }

    public static ArrayList<StarterCard> generateStarterCards() {
        // The starter cards are backwards so the image naming is reversed
        PlayableCardFrontside card81Frontside = new PlayableCardFrontside(null,
                new CardCorners(fungiCorner, plantCorner, animalCorner, insectCorner),
                "back_starter_1.png");
        PlayableCardBackside card81Backside = new PlayableCardBackside(null,
                new CardCorners(emptyCorner, plantCorner, emptyCorner, insectCorner),
                "front_starter_1.png",
                new CardItem[]{insectResource}
        );

        PlayableCardFrontside card82Frontside = new PlayableCardFrontside(null,
                new CardCorners(plantCorner, animalCorner, insectCorner, fungiCorner),
                "back_starter_2.png"
        );
        PlayableCardBackside card82Backside = new PlayableCardBackside(null,
                new CardCorners(animalCorner, emptyCorner, fungiCorner, emptyCorner),
                "front_starter_2.png",
                new CardItem[]{fungiResource}
        );

        PlayableCardFrontside card83Frontside = new PlayableCardFrontside(null,
                new CardCorners(insectCorner, animalCorner, plantCorner, fungiCorner),
                "back_starter_3.png"
        );
        PlayableCardBackside card83Backside = new PlayableCardBackside(null,
                new CardCorners(emptyCorner, emptyCorner, emptyCorner, emptyCorner),
                "front_starter_3.png",
                new CardItem[]{plantResource, fungiResource}
        );

        PlayableCardFrontside card84Frontside = new PlayableCardFrontside(null,
                new CardCorners(plantCorner, insectCorner, fungiCorner, animalCorner),
                "back_starter_4.png"
        );
        PlayableCardBackside card84Backside = new PlayableCardBackside(null,
                new CardCorners(emptyCorner, emptyCorner, emptyCorner, emptyCorner),
                "front_starter_4.png",
                new CardItem[]{animalResource, insectResource}
        );

        PlayableCardFrontside card85Frontside = new PlayableCardFrontside(null,
                new CardCorners(insectCorner, fungiCorner, animalCorner, plantCorner),
                "back_starter_5.png"
        );
        PlayableCardBackside card85Backside = new PlayableCardBackside(null,
                new CardCorners(emptyCorner, emptyCorner, hiddenCorner, hiddenCorner),
                "front_starter_5.png",
                new CardItem[]{animalResource, insectResource, plantResource}
        );

        PlayableCardFrontside card86Frontside = new PlayableCardFrontside(null,
                new CardCorners(fungiCorner, animalCorner, insectCorner, plantCorner),
                "back_starter_6.png"
        );
        PlayableCardBackside card86Backside = new PlayableCardBackside(null,
                new CardCorners(emptyCorner, emptyCorner, hiddenCorner, hiddenCorner),
                "front_starter_6.png",
                new CardItem[]{plantResource, animalResource, fungiResource}
        );

        return new ArrayList<>(List.of(
                new StarterCard(card81Frontside, card81Backside),
                new StarterCard(card82Frontside, card82Backside),
                new StarterCard(card83Frontside, card83Backside),
                new StarterCard(card84Frontside, card84Backside),
                new StarterCard(card85Frontside, card85Backside),
                new StarterCard(card86Frontside, card86Backside)
        ));
    }

    public static ArrayList<ObjectiveCard> generateObjectiveCards() {
        // Diagonals
        ObjectiveCard obj1 = new ObjectiveCard("front_objective_1.png", 2, new ArrangementCardPointsCondition(CardArrangement.FUNGI_RIGHT_DIAG));
        ObjectiveCard obj2 = new ObjectiveCard("front_objective_2.png", 2, new ArrangementCardPointsCondition(CardArrangement.PLANT_LEFT_DIAG));
        ObjectiveCard obj3 = new ObjectiveCard("front_objective_3.png", 2, new ArrangementCardPointsCondition(CardArrangement.ANIMAL_RIGHT_DIAG));
        ObjectiveCard obj4 = new ObjectiveCard("front_objective_4.png", 2, new ArrangementCardPointsCondition(CardArrangement.INSECT_LEFT_DIAG));
        // Patterns
        ObjectiveCard obj5 = new ObjectiveCard("front_objective_5.png", 3, new ArrangementCardPointsCondition(CardArrangement.FUNGI_PATTERN));
        ObjectiveCard obj6 = new ObjectiveCard("front_objective_6.png", 3, new ArrangementCardPointsCondition(CardArrangement.PLANT_PATTERN));
        ObjectiveCard obj7 = new ObjectiveCard("front_objective_7.png", 3, new ArrangementCardPointsCondition(CardArrangement.ANIMAL_PATTERN));
        ObjectiveCard obj8 = new ObjectiveCard("front_objective_8.png", 3, new ArrangementCardPointsCondition(CardArrangement.INSECT_PATTERN));
        // Resources
        ObjectiveCard obj9 = new ObjectiveCard("front_objective_9.png", 2, new ItemsCardPointsCondition(new GameItemsCollection(0, 3, 0, 0, 0, 0, 0)));
        ObjectiveCard obj10 = new ObjectiveCard("front_objective_10.png", 2, new ItemsCardPointsCondition(new GameItemsCollection(0, 0, 0, 3, 0, 0, 0)));
        ObjectiveCard obj11 = new ObjectiveCard("front_objective_11.png", 2, new ItemsCardPointsCondition(new GameItemsCollection(3, 0, 0, 0, 0, 0, 0)));
        ObjectiveCard obj12 = new ObjectiveCard("front_objective_12.png", 2, new ItemsCardPointsCondition(new GameItemsCollection(0, 0, 3, 0, 0, 0, 0)));
        // Objects
        ObjectiveCard obj13 = new ObjectiveCard("front_objective_13.png", 3, new ItemsCardPointsCondition(new GameItemsCollection(0, 0, 0, 0, 1, 1, 1)));
        ObjectiveCard obj14 = new ObjectiveCard("front_objective_14.png", 2, new ItemsCardPointsCondition(new GameItemsCollection(0, 0, 0, 0, 0, 2, 0)));
        ObjectiveCard obj15 = new ObjectiveCard("front_objective_15.png", 2, new ItemsCardPointsCondition(new GameItemsCollection(0, 0, 0, 0, 2, 0, 0)));
        ObjectiveCard obj16 = new ObjectiveCard("front_objective_16.png", 2, new ItemsCardPointsCondition(new GameItemsCollection(0, 0, 0, 0, 0, 0, 2)));

        return new ArrayList<>(List.of(obj1, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, obj13, obj14, obj15, obj16));
    }
}
