package it.polimi.ingsw.lb03.models;

import it.polimi.ingsw.lb03.models.cards.CardItem;

import java.io.Serializable;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

import static it.polimi.ingsw.lb03.CLI.CLIUtil.*;

/**
 * Used to keep track of the items (resources or objects) a card contains
 */
public class GameItemsCollection implements Serializable {

    private int animal = 0;
    private int fungi = 0;
    private int insect = 0;
    private int plant = 0;
    private int inkwell = 0;
    private int manuscript = 0;
    private int quill = 0;

    public GameItemsCollection() {
    }

    public GameItemsCollection(int animal, int fungi, int insect, int plant) {
        this.animal = animal;
        this.fungi = fungi;
        this.insect = insect;
        this.plant = plant;
    }

    public GameItemsCollection(int animal, int fungi, int insect, int plant, int inkwell, int manuscript, int quill) {
        this.animal = animal;
        this.fungi = fungi;
        this.insect = insect;
        this.plant = plant;
        this.inkwell = inkwell;
        this.manuscript = manuscript;
        this.quill = quill;
    }

    public GameItemsCollection copy() {
        return new GameItemsCollection(animal, fungi, insect, plant, inkwell, manuscript, quill);
    }

    public void remove(CardItem item) {
        add(item, -1);
    }

    public void add(CardItem item) {
        add(item, 1);
    }

    private void add(CardItem item, int amount) {
        if (item == null)
            return;

        switch (item) {
            case FUNGI -> addFungi(amount);
            case ANIMAL -> addAnimal(amount);
            case INSECT -> addInsect(amount);
            case PLANT -> addPlant(amount);
            case QUILL -> addQuill(amount);
            case INKWELL -> addInkwell(amount);
            case MANUSCRIPT -> addManuscript(amount);
        }
    }

    public void addAnimal(int animal) {
        this.animal += animal;
    }

    public void addFungi(int fungi) {
        this.fungi += fungi;
    }

    public void addInsect(int insect) {
        this.insect += insect;
    }

    public void addPlant(int plant) {
        this.plant += plant;
    }

    public void addInkwell(int inkwell) {
        this.inkwell += inkwell;
    }

    public void addManuscript(int manuscript) {
        this.manuscript += manuscript;
    }

    public void addQuill(int quill) {
        this.quill += quill;
    }

    public int getAnimal() {
        return animal;
    }

    public int getFungi() {
        return fungi;
    }

    public int getInsect() {
        return insect;
    }

    public int getPlant() {
        return plant;
    }

    public int getInkwell() {
        return inkwell;
    }

    public int getManuscript() {
        return manuscript;
    }

    public int getQuill() {
        return quill;
    }

    public int getCollectionLenght() {
        return animal + fungi + insect + plant + inkwell + manuscript;
    }

    /**
     * Adds the items of the given collection to this collection by summing them
     *
     * @param collection the collection to add
     */
    public void add(GameItemsCollection collection) {
        this.animal += collection.getAnimal();
        this.fungi += collection.getFungi();
        this.insect += collection.getInsect();
        this.plant += collection.getPlant();
        this.inkwell += collection.getInkwell();
        this.manuscript += collection.getManuscript();
        this.quill += collection.getQuill();
    }

    /**
     * Removes the items of the given collection from this collection by subtracting them
     *
     * @param collection the collection to remove
     */
    public void remove(GameItemsCollection collection) {
        this.animal -= collection.getAnimal();
        this.fungi -= collection.getFungi();
        this.insect -= collection.getInsect();
        this.plant -= collection.getPlant();
        this.inkwell -= collection.getInkwell();
        this.manuscript -= collection.getManuscript();
        this.quill -= collection.getQuill();
    }

    /**
     * Checks if this collection contains the resources of the given collection
     *
     * @param collection the collection to check
     * @return true if this collection contains the resources of the given collection, false otherwise
     */
    public boolean containsResources(GameItemsCollection collection) {
        return this.animal >= collection.getAnimal() &&
                this.fungi >= collection.getFungi() &&
                this.insect >= collection.getInsect() &&
                this.plant >= collection.getPlant();
    }

    public List<Integer> asList() {
        return Arrays.asList(
                animal,
                fungi,
                insect,
                plant,
                inkwell,
                manuscript,
                quill
        );
    }

    @Override
    public String toString() {
        return "GameItemsCollection{" +
                "animal=" + animal +
                ", fungi=" + fungi +
                ", insect=" + insect +
                ", plant=" + plant +
                ", inkwell=" + inkwell +
                ", manuscript=" + manuscript +
                ", quill=" + quill +
                '}';
    }

    public String toStringCLI() {
        return RED_COLOR + "FUNGI = " + fungi + ", " +
                GREEN_COLOR + "PLANT = " + plant + ", " +
                CYAN_COLOR + "ANIMAL = " + animal + ", " +
                PURPLE_COLOR + "INSECT = " + insect + "\n" +
                RESET_COLOR + "INKWELL = " + inkwell + ", " +
                "MANUSCRIPT = " + manuscript + ", " +
                "QUILL = " + quill;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        GameItemsCollection that = (GameItemsCollection) o;
        return animal == that.animal && fungi == that.fungi && insect == that.insect && plant == that.plant && inkwell == that.inkwell && manuscript == that.manuscript && quill == that.quill;
    }

    @Override
    public int hashCode() {
        return Objects.hash(animal, fungi, insect, plant, inkwell, manuscript, quill);
    }
}
