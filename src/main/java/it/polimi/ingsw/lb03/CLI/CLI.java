package it.polimi.ingsw.lb03.CLI;

import it.polimi.ingsw.lb03.CLI.printers.*;
import it.polimi.ingsw.lb03.GUI.maths.Vector2;
import it.polimi.ingsw.lb03.controllers.CLIController;
import it.polimi.ingsw.lb03.controllers.GameState;
import it.polimi.ingsw.lb03.controllers.Store;
import it.polimi.ingsw.lb03.models.GameItemsCollection;
import it.polimi.ingsw.lb03.models.MatchInfo;
import it.polimi.ingsw.lb03.models.Player;
import it.polimi.ingsw.lb03.models.cards.objective.ObjectiveCard;
import it.polimi.ingsw.lb03.models.cards.playable.PlayableCard;
import it.polimi.ingsw.lb03.models.cards.playable.PlayableCardFace;
import it.polimi.ingsw.lb03.models.cards.playable.PlayableGoldCardFrontside;
import it.polimi.ingsw.lb03.utils.Logger;

import java.util.*;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Predicate;

import static it.polimi.ingsw.lb03.CLI.CLIUtil.*;

public class CLI {
    public static void main(String[] args) {
        Store.getInstance().setController(new CLIController());
        System.out.println();
        clearConsole();
        printTitle();
        CLI cli = new CLI();
        Store.getInstance().setCli(cli);
        cli.tasks.add(cli::login);

        while (cli.running) {
            if (!cli.tasks.isEmpty()) {
                cli.tasks.pop().run();
            }
        }
    }

    private boolean running = true;
    private final Scanner scanner = new Scanner(System.in);
    private CLIScene currentScene = CLIScene.LOGIN;
    private PlayableCard starterCard;
    private ArrayList<PlayableCard> playerHand = new ArrayList<>();
    private CLIBoard cliBoard;
    private ArrayList<PlayableCard> drawableCards = new ArrayList<>();
    private ObjectiveCard[] objectiveCards;
    private GameItemsCollection itemsOwned;
    private MatchInfo[] gameList;
    private Player[] lobbyPlayers;
    private int points;
    private int lobbyMaxPlayers;
    private PlayableCard lastPlacedCard;
    private Vector2 lastPlacedCoordinates;
    private final Stack<Runnable> tasks = new Stack<>();
    private String playerUsername;
    private boolean isLastRound = false;
    private ConsoleReaderThread readerThread;
    private boolean gameFinished = false;
    private HashMap<Vector2, PlayableCard> placedCards = new HashMap<>();
    private HashMap<String, Integer> scores = new HashMap<>();

    public void addTask(Runnable task) {
        tasks.add(task);
    }

    public void setGameList(MatchInfo[] gameList) {
        this.gameList = gameList;
    }

    public void setLobbyPlayers(Player[] lobbyPlayers) {
        this.lobbyPlayers = lobbyPlayers;
    }

    public void setLobbyMaxPlayers(int lobbyMaxPlayers) {
        this.lobbyMaxPlayers = lobbyMaxPlayers;
    }

    public void removePlayerFromLobby(String username) {
        lobbyPlayers = Arrays.stream(lobbyPlayers).filter(p -> !p.getName().equals(username)).toArray(Player[]::new);
    }

    public void setPoints(int points) {
        this.points = points;
    }

    public CLIScene getCurrentScene() {
        return currentScene;
    }

    public void stopReading() {
        readerThread.stopReading();
    }

    public static void printTitle() {
        System.out.println(" ██████╗  ██████╗  ███████╗  ████████╗ ██╗   ██╗          " + RED_COLOR + "███╗  ██╗  ██████╗ " + GREEN_COLOR + "████████╗ ██╗   ██╗ " + CYAN_COLOR + "███████╗   ██████╗  " + PURPLE_COLOR + "██╗      ██╗  ███████╗" + RESET_COLOR);
        System.out.println("██╔════╝ ██╔═══██╗ ██╔═══██╗ ██╔═════╝ ╚██╗ ██╔╝    ██╗   " + RED_COLOR + "████╗ ██║ ██╔═══██╗" + GREEN_COLOR + "   ██╔══╝ ██║   ██║ " + CYAN_COLOR + "██╔═══██╗ ██╔═══██╗ " + PURPLE_COLOR + "██║      ██║ ██╔═════╝" + RESET_COLOR);
        System.out.println("██║      ██║   ██║ ██║   ██║ █████╗     ╚═██╔═╝    ████╗  " + RED_COLOR + "██╔██╗██║ ████████║" + GREEN_COLOR + "   ██║    ██║   ██║ " + CYAN_COLOR + "███████╔╝ ████████║ " + PURPLE_COLOR + "██║      ██║ ╚██████╗ " + RESET_COLOR);
        System.out.println("██║      ██║   ██║ ██║   ██║ ██╔══╝     ██╔╝██╗     ██╔╝  " + RED_COLOR + "██║╚████║ ██╔═══██║" + GREEN_COLOR + "   ██║    ██║   ██║ " + CYAN_COLOR + "██╔═══██╗ ██╔═══██║ " + PURPLE_COLOR + "██║      ██║  ╚════██╗" + RESET_COLOR);
        System.out.println("╚██████╗ ╚██████╔╝ ███████╔╝ ████████╗ ██╔╝ ╚██╗    ╚═╝   " + RED_COLOR + "██║ ║███║ ██║   ██║" + GREEN_COLOR + "   ██║    ╚██████╔╝ " + CYAN_COLOR + "██║   ██║ ██║   ██║ " + PURPLE_COLOR + "███████╗ ██║ ███████╔╝" + RESET_COLOR);
        System.out.println(" ╚═════╝  ╚═════╝  ╚══════╝  ╚═══════╝ ╚═╝   ╚═╝          " + RED_COLOR + "╚═╝ ╚═══╝ ╚═╝   ╚═╝" + GREEN_COLOR + "   ╚═╝     ╚═════╝  " + CYAN_COLOR + "╚═╝   ╚═╝ ╚═╝   ╚═╝ " + PURPLE_COLOR + "╚══════╝ ╚═╝ ╚══════╝ " + RESET_COLOR);
        System.out.println();
        System.out.println(BOLD_COLOR + "Hey, if you play Codex Naturalis you must be a FUN-GI at parties! :)" + RESET_COLOR);
    }

    public static void printYouWon() {
        System.out.println("██╗   ██╗  ██████╗  ██╗   ██╗           ██╗     ██╗  ██████╗  ███╗  ██╗ ██╗");
        System.out.println(" ██║ ██║  ██╔═══██╗ ██║   ██║    ██╗    ██║     ██║ ██╔═══██╗ ████╗ ██║ ██║");
        System.out.println("  ████╔╝  ██║   ██║ ██║   ██║   ████╗   ██║ ██╗ ██║ ██║   ██║ ██╔██╗██║ ██║");
        System.out.println("   ██╔╝   ██║   ██║ ██║   ██║    ██╔╝    ████████╔╝ ██║   ██║ ██║╚████║ ╚═╝");
        System.out.println("   ██║    ╚██████╔╝ ╚██████╔╝    ╚═╝      ██╔═██╔╝  ╚██████╔╝ ██║ ║███║ ██╗");
        System.out.println("   ╚═╝     ╚═════╝   ╚═════╝              ╚═╝ ╚═╝    ╚═════╝  ╚═╝ ╚═══╝ ╚═╝");
    }

    public String readLine() {
        AtomicReference<String> input = new AtomicReference<>("");
        readerThread = new ConsoleReaderThread(input);
        readerThread.start();
        try {
            readerThread.join();
        } catch (InterruptedException e) {
            Logger.log.Warn("Error reading from console");
        }

        return input.get();
    }

    private String read(String message, String... allowedValues) {
        do {
            System.out.println(message);
            String input;
            do {
                input = readLine();
                if (input == null) {
                    return null;
                }
                input = input.trim().toLowerCase();
            } while (input.isEmpty());

            if (allowedValues.length == 0) {
                return input;
            }
            for (String allowedValue : allowedValues) {
                if (input.equals(allowedValue)) {
                    return input;
                }
            }
            System.out.println();
            System.out.println("Invalid input, try again!");
            System.out.println();
        } while (true);
    }

    private String read(String message, Predicate<String> validator) {
        do {
            System.out.println(message);
            String input;
            input = readLine();
            if (input == null) {
                return null;
            }
            input = input.trim().toLowerCase();
            if (validator.test(input)) {
                return input;
            }
            System.out.println();
            System.out.println("Invalid input, try again!");
            System.out.println();
        } while (true);
    }

    private Integer readInt(String message, int... allowedValues) {
        do {
            System.out.println(message);
            System.out.println(">>> ");
            String input = readLine();
            if (input == null) {
                return null;
            }
            try {
                int inputInt = Integer.parseInt(input.trim());
                if (allowedValues.length == 0) {
                    return inputInt;
                }
                for (int allowedValue : allowedValues) {
                    if (inputInt == allowedValue) {
                        return inputInt;
                    }
                }
                System.out.println();
                System.out.println("Invalid input, try again!");
                System.out.println();
            } catch (NumberFormatException e) {
                System.out.println();
                System.out.println("Invalid input, try again!");
                System.out.println();
            }
        } while (true);
    }

    private Integer readInt(String message, Predicate<Integer> validator) {
        do {
            System.out.println(message);
            System.out.println(">>>");
            String input = readLine();
            if (input == null) {
                return null;
            }
            try {
                int inputInt = Integer.parseInt(input.trim());
                if (validator.test(inputInt)) {
                    return inputInt;
                }
                System.out.println();
                System.out.println("Invalid input, try again!");
                System.out.println();
            } catch (NumberFormatException e) {
                System.out.println();
                System.out.println("Invalid input, try again!");
                System.out.println();
            }
        } while (true);
    }

    /**
     * Starting the application, user inputs a name
     */
    public void login() {
        System.out.println();
        System.out.println("Press enter to start");
        System.out.println(">>>");
        scanner.nextLine();

        clearConsole();
        playerUsername = read("Enter your name\n>>>", (v) -> !v.trim().isEmpty());

        Store.getInstance().setUsername(playerUsername);
        Store.getInstance().getController().connectToServerHub();

        clearConsole();
        System.out.println("Welcome, " + BOLD_COLOR + playerUsername + RESET_COLOR);
        System.out.println();
        tasks.add(this::showGameListMenu);
    }

    /**
     * The player chooses between creating a game or joining one
     */
    public void showGameListMenu() {
        System.out.println("Select an input:");
        System.out.println(BOLD_COLOR + "\"Create\":\t" + RESET_COLOR + "Create a new game");
        System.out.println(BOLD_COLOR + "\"Join\":\t\t" + RESET_COLOR + "Join a specific game");
        String input = read(">>>", "create", "join");

        switch (input) {
            case "create" -> {
                System.out.println();
                Integer maxPlayers = readInt("Select the number of players: (2/3/4)", 2, 3, 4);

                currentScene = CLIScene.LOBBY;
                Store.getInstance().getController().createNewGame(maxPlayers);
                currentScene = CLIScene.LOBBY;
            }
            case "join" -> {
                currentScene = CLIScene.GAME_LIST;
                showActiveGames();
                System.out.println();
                int selectedGameIndex = readInt("Select the game you want to join:", (v) -> v >= 1 && v <= gameList.length);

                currentScene = CLIScene.LOBBY;
                Store.getInstance().getController().joinGame(gameList[selectedGameIndex - 1]);
            }
        }
    }

    /**
     * User joined a lobby and now sees updates on how many users are in it
     */
    public void showPresence() {
        clearConsole();
        System.out.println("Waiting for players... (" + lobbyPlayers.length + "/" + lobbyMaxPlayers + ")");

        for (Player p : lobbyPlayers) {
            System.out.println(p.getName());
        }
    }

    /**
     * This lobby's number of players has been fulfilled and now the game starts, giving players their starting goods
     */
    public void gameSetup(PlayableCard starterCard, ArrayList<PlayableCard> playerHand,
                          ArrayList<ObjectiveCard> globalObjectives, ArrayList<ObjectiveCard> choosableObjectives) {
        currentScene = CLIScene.GAME;
        String input = "";
        Integer index = 0;
        Scanner scanner = new Scanner(System.in);
        PlayableCardFacePrinter printer;
        ObjectivePrinter objectivePrinter;
        this.starterCard = starterCard;
        this.playerHand = playerHand;
        objectiveCards = new ObjectiveCard[3];
        objectiveCards[0] = globalObjectives.getFirst();
        objectiveCards[1] = globalObjectives.get(1);
        itemsOwned = new GameItemsCollection(0, 0, 0, 0, 0, 0, 0);

        clearConsole();
        System.out.println("This is your starter card:");
        System.out.println();
        System.out.println("Front:");
        printer = new PlayableCardFrontsidePrinter(starterCard.getFrontside());
        printer.printCard();
        System.out.println("Back:");
        printer = new PlayableCardBacksidePrinter(starterCard.getBackside());
        printer.printCard();
        input = read("Choose a starting face (front/back):", "front", "back");
        if (input == null) {
            return;
        }
        if (input.equals("front")) {
            this.starterCard.setActiveFace(this.starterCard.getFrontside());
        } else {
            this.starterCard.setActiveFace(this.starterCard.getBackside());
        }

        cliBoard = new CLIBoard(this.starterCard.getActiveFace());
        cliBoard.addCardsPositions(new Vector2(0, 0));
        placedCards.put(new Vector2(0, 0), this.starterCard);
        lastPlacedCard = this.starterCard;
        lastPlacedCoordinates = new Vector2(0, 0);

        Store.getInstance().getController().sendPlacedCardMessage(this.starterCard.getActiveFace(), Vector2.zero);

        clearConsole();
        System.out.println("These are your global objectives:");
        System.out.println();
        objectivePrinter = new ObjectivePrinter(objectiveCards[0]);
        objectivePrinter.print();
        System.out.println();
        objectivePrinter = new ObjectivePrinter(objectiveCards[1]);
        objectivePrinter.print();
        System.out.println();
        input = read("Press enter to continue:", (v) -> true);
        if (input == null) {
            return;
        }

        clearConsole();
        System.out.println("These are the secret objectives you can choose:");
        System.out.println();
        objectivePrinter = new ObjectivePrinter(choosableObjectives.getFirst());
        objectivePrinter.print();
        System.out.println();
        objectivePrinter = new ObjectivePrinter(choosableObjectives.get(1));
        objectivePrinter.print();
        System.out.println();
        index = readInt("Choose one of them (1/2):", 1, 2);
        if (index == null) {
            return;
        }
        objectiveCards[2] = choosableObjectives.get(index - 1);
        Store.getInstance().getController().chooseSecretObjective(objectiveCards[2]);

        clearConsole();
        System.out.println("Waiting for other players to choose");
    }

    /**
     * Called by the controller, handles "name already taken" error message
     */
    public void nameAlreadyTaken() {
        printError("Error: Username already taken for this game");
        System.out.println("Press enter to continue");
        System.out.println(">>>");
        scanner.nextLine();
        Store.getInstance().getController().closeSocket();
        tasks.add(this::login);
    }

    /**
     * Called by the controller, handles "next turn" message
     *
     * @param username next turn's player
     */

    public void nextTurn(String username) {
        clearConsole();
        if (!isLastRound) {
            System.out.println("It is now " + username + "'s turn");
        } else {
            System.out.println("It is now " + username + "'s last turn");
        }
    }

    /**
     * Called by the controller, handles "last round" message
     *
     * @param startedBy player that got to 20 points
     */
    public void lastRound(String startedBy) {
        isLastRound = true;
        System.out.println();
        if (startedBy.equals(playerUsername)) {
            System.out.println("You reached 20 points!");
        } else {
            System.out.println(startedBy + " reached 20 points!");
        }
        System.out.println("The game will end at the end of this turn rotation");
        System.out.println();
    }

    /**
     * Called by the controller, handles "game ended" message
     *
     * @param scores list of players with their scores, sorted by score
     */
    public void gameEnded(List<Map.Entry<String, Integer>> scores) {
        gameFinished = true;
        clearConsole();
        if (scores.getFirst().getKey().equals(playerUsername)) {
            printYouWon();
        }
        System.out.println();
        System.out.println("Game ended");
        System.out.println("Here are the scores:");
        System.out.println();
        this.scores.forEach((key, value) -> System.out.println(BOLD_COLOR + key + ": " + value + " points"));
        System.out.println();
        exit();
    }

    public void exit() {
        System.out.println("Thank you for playing!");
        System.out.println("Press enter to return back to the lobby");
        System.out.println(">>>");
        scanner.nextLine();
        currentScene = CLIScene.LOGIN;
        Store.getInstance().getController().leaveLobby();
    }

    /**
     * Player turn loop, called everytime it is this player's turn, and looped until a card is drawn
     */
    public void yourTurnLoop() {
        String input = "";
        String coordinates;
        Integer selectedCardNumber;

        clearConsole();
        if (!isLastRound) {
            System.out.println("It is now your turn");
        } else {
            System.out.println("It is now your" + BOLD_COLOR + "last" + RESET_COLOR + "turn");
        }
        while (Store.getInstance().getGameState() != GameState.WAITING && !gameFinished) {
            System.out.println();
            System.out.println();
            input = read("Select an action or enter \"commands\" to see this game's commands", (v) -> true);
            if (input == null) {
                return;
            }

            switch (input) {
                case "board":
                    clearConsole();
                    System.out.println("Here is what your board looks like:");
                    System.out.println();
                    printPlayerBoard();
                    break;
                case "card":
                    System.out.println();
                    coordinates = read("Input the coordinates of the card (x,y):\n>>>", this::checkCardCoordinates);
                    if (coordinates == null) {
                        return;
                    }
                    clearConsole();
                    System.out.println("Here is your selected card and its details:");
                    printSelectedCard(coordinates);
                    break;
                case "hand":
                    clearConsole();
                    System.out.println("Here is your hand:");
                    System.out.println();
                    printPlayerHand();
                    break;
                case "place":
                    if (Store.getInstance().getGameState() == GameState.PLACING) {
                        String selectedCardFace;
                        System.out.println();
                        selectedCardNumber = readInt("Input the number of the card you want to place (1-3)", 1, 2, 3);
                        if (selectedCardNumber == null) {
                            return;
                        }
                        System.out.println();
                        selectedCardFace = read("Input the face (front/back)\n>>>", "front", "back");
                        if (selectedCardFace == null) {
                            return;
                        }
                        System.out.println();
                        coordinates = read("Input the coordinates x,y\n>>>", this::checkPlacementCoordinates);
                        if (coordinates == null) {
                            return;
                        }
                        placeCard(selectedCardNumber - 1, selectedCardFace.toLowerCase(), coordinates);
                    } else {
                        System.out.println();
                        System.out.println("You already placed a card, dumbahh");
                    }
                    break;
                case "drawable cards":
                    clearConsole();
                    System.out.println("Here are the cards you can draw:");
                    System.out.println();
                    printDrawableCards();
                    break;
                case "draw":
                    if (Store.getInstance().getGameState() == GameState.DRAWING) {
                        System.out.println();
                        selectedCardNumber = readInt("Input the number of the card you want to draw (1-6)", 1, 2, 3, 4, 5, 6);
                        if (selectedCardNumber == null) {
                            return;
                        }
                        Store.getInstance().getController().drawCard(selectedCardNumber - 1);
                        playerHand.add(drawableCards.get(selectedCardNumber - 1));

                        clearConsole();
                        Store.getInstance().setGameState(GameState.WAITING);
                    } else {
                        System.out.println();
                        System.out.println("You need to place a card before drawing, dumbahh");
                    }
                    break;
                case "stats":
                    clearConsole();
                    System.out.println("Here are your stats:");
                    System.out.println();
                    printPlayerStats();
                    break;
                case "objectives":
                    clearConsole();
                    System.out.println("Here are your objectives:");
                    System.out.println();
                    printPlayerObjectives();
                    break;
                case "leaderboard":
                    clearConsole();
                    System.out.println("Here is the current game leaderboard:");
                    System.out.println();
                    printGameLeaderboard();
                    break;
                case "commands":
                    clearConsole();
                    printCommands();
                    break;
                case "rules":
                    clearConsole();
                    printRules();
                    break;
                case "exit":
                    System.out.println();
                    String exit = read("Are you sure you want to exit the game? (Yes/No)\n>>>", "yes", "no");
                    if (exit == null) {
                        return;
                    }
                    if (exit.equals("yes")) {
                        exit();
                    } else {
                        System.out.println();
                        System.out.println("Keep playing!");
                        System.out.println("(Fun fact: 90% of gambling addicts quit right before they're about to hit it big)");
                    }
                default:
                    System.out.println();
                    System.out.println("Invalid input, try again");
            }
        }
    }

    public void showActiveGames() {
        clearConsole();
        if (gameList.length == 0) {
            System.out.println("No active games at the moment");
            return;
        }
        System.out.println("Here are the active games:");

        for (int i = 0; i < gameList.length; i++) {
            if (gameList[i].getPlayers().length != 0) {
                System.out.println("\"" + BOLD_COLOR + (i + 1) + "\"" + RESET_COLOR + ": " + BOLD_COLOR + gameList[i].getName() + RESET_COLOR + " (" + gameList[i].getPlayers().length + "/" + gameList[i].getMaxPlayers() + ")");
            }
        }
    }

    /**
     * @return the coordinates as a Vector2
     */
    public Vector2 stringToVector2(String coordinates) {
        String[] arrayXY = coordinates.split(",");
        float x = Integer.parseInt(arrayXY[0].trim());
        float y = Integer.parseInt(arrayXY[1].trim());
        return new Vector2(x, y);
    }

    /**
     * @return true if there is a card placed in this position
     */
    public boolean checkCardCoordinates(String coordinates) {
        Vector2 coords = stringToVector2(coordinates);
        for (Vector2 i : cliBoard.getCardsPositions()) {
            if (coords.equals(i))
                return true;
        }
        return false;
    }

    /**
     * @return true if I can place a card in this position
     */
    public boolean checkPlacementCoordinates(String coordinates) {
        if (!coordinates.matches("-?\\d+,-?\\d+")) {
            return false;
        }
        Vector2 coords = stringToVector2(coordinates);
        for (Vector2 i : cliBoard.getAvailablePositions()) {
            if (coords.equals(i))
                return true;
        }
        return false;
    }

    public void printPlayerBoard() {
        cliBoard.printBoard();
    }

    /**
     * Prints a card's face placed on the board based on its position
     * The face shown could be both a back face or a front face (Gold or Resource)
     *
     * @param coordinates position of the card the user wants to see
     */
    public void printSelectedCard(String coordinates) {
        PlayableCardFacePrinter printer;
        PlayableCard selectedCard = placedCards.get(stringToVector2(coordinates));
        if (selectedCard.getActiveFace() == selectedCard.getBackside()) {
            printer = new PlayableCardBacksidePrinter(selectedCard.getBackside());
        } else if (selectedCard.getFrontside().isGold()) {
            printer = new PlayableGoldCardFrontsidePrinter((PlayableGoldCardFrontside) selectedCard.getFrontside());
        } else {
            printer = new PlayableCardFrontsidePrinter(selectedCard.getFrontside());
        }
        printer.printCard();
    }

    /**
     * Prints the player's hand (both face for all three cards, that could be Resource or Gold cards)
     * If the player has already placed a card, it shows the remaining two cards
     */
    public void printPlayerHand() {
        PlayableCardFacePrinter printer;
        int n = (Store.getInstance().getGameState() == GameState.DRAWING) ? 2 : 3;
        for (int i = 0; i < n; i++) {
            System.out.println("Card no. " + (i + 1));
            System.out.println("Front:");
            if (playerHand.get(i).getFrontside().isGold()) {
                printer = new PlayableGoldCardFrontsidePrinter((PlayableGoldCardFrontside) playerHand.get(i).getFrontside());
            } else {
                printer = new PlayableCardFrontsidePrinter(playerHand.get(i).getFrontside());
            }
            printer.printCard();
            System.out.println("Back:");
            printer = new PlayableCardBacksidePrinter(playerHand.get(i).getBackside());
            printer.printCard();
        }
    }

    /**
     * Sends a "placed card" message and sets the new card in the board grid and this turn state to Drawing
     * Saves the card placed and its coordinates for an eventual undo/deletion of the card called by the server
     *
     * @param n           the index of the card in the hand (0-2)
     * @param face        string with allowed values "front" or "back"
     * @param coordinates string with the coordinates, written as "x,y"
     */
    public void placeCard(int n, String face, String coordinates) {
        PlayableCardFace placedCardFace;
        Vector2 coords = stringToVector2(coordinates);
        lastPlacedCard = playerHand.get(n);
        lastPlacedCoordinates = coords;
        if (face.equals("front")) {
            placedCardFace = playerHand.get(n).getFrontside();
            lastPlacedCard.setActiveFace(lastPlacedCard.getFrontside());
        } else {
            placedCardFace = playerHand.get(n).getBackside();
            lastPlacedCard.setActiveFace(lastPlacedCard.getBackside());
        }
        Store.getInstance().getController().sendPlacedCardMessage(placedCardFace, coords);
        cliBoard.addCardToGrid(lastPlacedCard.getActiveFace(), lastPlacedCoordinates);
        Store.getInstance().setGameState(GameState.DRAWING);
        placedCards.put(lastPlacedCoordinates, lastPlacedCard);
        cliBoard.addCardsPositions(lastPlacedCoordinates);
    }

    /**
     * Called by the controller, handles "placement accepted" message
     * Removes the placed card from player's hand
     */
    public void placementAccepted() {
        for (int i = 0; i < 3; i++) {
            if (playerHand.get(i).equals(lastPlacedCard)) {
                playerHand.remove(i);
                break;
            }
        }
    }

    /**
     * Called by the controller, handles "undo placement" error message
     * Deletes the card from the board grid and re-sets this turn state from Drawing to Placing
     */
    public void undoPlacement() {
        clearConsole();
        cliBoard.removeCardFromGrid(lastPlacedCoordinates);
        placedCards.remove(lastPlacedCoordinates, lastPlacedCard);
        cliBoard.removeCardsPositions(lastPlacedCoordinates);
        Store.getInstance().setGameState(GameState.PLACING);
        System.out.println();
        System.out.println("You don't have the resources to place this card here");
        System.out.println("Try placing another card or flip this one");
        System.out.println();
        System.out.println("Select an action or enter \"commands\" to see this game's commands");
        System.out.println(">>>");

    }

    public void printPlayerStats() {
        System.out.println(BOLD_COLOR + "Points: " + RESET_COLOR + points);
        System.out.println();
        System.out.println(BOLD_COLOR + "Items owned:" + RESET_COLOR);
        System.out.println(itemsOwned.toStringCLI());
    }

    /**
     * Prints the visible face of all 6 drawable cards
     */
    public void printDrawableCards() {
        PlayableCardFacePrinter printer;
        System.out.println("Gold cards:");
        System.out.println();
        System.out.println("Card no. 1 (Back side):");
        printer = new PlayableCardBacksidePrinter(drawableCards.getFirst().getBackside());
        printer.printCard();
        System.out.println("Card no. 2 (Front side):");
        printer = new PlayableGoldCardFrontsidePrinter((PlayableGoldCardFrontside) drawableCards.get(1).getFrontside());
        printer.printCard();
        System.out.println("Card no. 3 (Front side):");
        printer = new PlayableGoldCardFrontsidePrinter((PlayableGoldCardFrontside) drawableCards.get(2).getFrontside());
        printer.printCard();
        System.out.println("Resource cards:");
        System.out.println();
        System.out.println("Card no. 4 (Back side):");
        printer = new PlayableCardBacksidePrinter(drawableCards.get(3).getBackside());
        printer.printCard();
        System.out.println("Card no. 5 (Front side):");
        if (drawableCards.get(4).getFrontside().isGold()) {
            printer = new PlayableGoldCardFrontsidePrinter((PlayableGoldCardFrontside) drawableCards.get(4).getFrontside());
        } else {
            printer = new PlayableCardFrontsidePrinter(drawableCards.get(4).getFrontside());
        }
        printer.printCard();
        System.out.println("Card no. 6 (Front side):");
        if (drawableCards.get(5).getFrontside().isGold()) {
            printer = new PlayableGoldCardFrontsidePrinter((PlayableGoldCardFrontside) drawableCards.get(5).getFrontside());
        } else {
            printer = new PlayableCardFrontsidePrinter(drawableCards.get(5).getFrontside());
        }

        printer.printCard();

    }

    public void setDrawableCards(ArrayList<PlayableCard> newDrawableCards) {
        this.drawableCards = newDrawableCards;
    }

    public void printPlayerObjectives() {
        ObjectivePrinter objectivePrinter;
        System.out.println("Common objectives:");
        System.out.println();
        objectivePrinter = new ObjectivePrinter(objectiveCards[0]);
        objectivePrinter.print();
        System.out.println();
        objectivePrinter = new ObjectivePrinter(objectiveCards[1]);
        objectivePrinter.print();
        System.out.println();
        System.out.println("Your secret objective:");
        System.out.println();
        objectivePrinter = new ObjectivePrinter(objectiveCards[2]);
        objectivePrinter.print();
    }

    public void setScores(HashMap<String, Integer> scores) {
        this.scores = scores;
    }

    /**
     * Prints all players with their current points
     */
    public void printGameLeaderboard() {
        scores.forEach((key, value) -> System.out.println(BOLD_COLOR + key + ": " + value + " points"));
    }

    public void printError(String error) {
        System.out.println(RED_COLOR + error + RESET_COLOR);
    }

    public void printCommands() {
        System.out.println("Game commands:");
        System.out.println(BOLD_COLOR + "\"Commands\":\t\t\t" + RESET_COLOR + "If you are here I guess you figured it out :)");
        System.out.println(BOLD_COLOR + "\"Board\":\t\t\t" + RESET_COLOR + "Show your board, as a map of cards with coordinates");
        System.out.println(BOLD_COLOR + "\"Place\":\t\t\t" + RESET_COLOR + "Place a card on the board");
        System.out.println(BOLD_COLOR + "\"Card\":\t\t\t\t" + RESET_COLOR + "Show a card details; you will be required to input its coordinates");
        System.out.println(BOLD_COLOR + "\"Hand\":\t\t\t\t" + RESET_COLOR + "Show the three cards in your hand");
        System.out.println(BOLD_COLOR + "\"Objectives\":\t\t" + RESET_COLOR + "Show your objectives");
        System.out.println(BOLD_COLOR + "\"Stats\":\t\t\t" + RESET_COLOR + "Show your stats; stats include your points and your items");
        System.out.println(BOLD_COLOR + "\"Leaderboard\":\t\t" + RESET_COLOR + "Show the current game leaderboard");
        System.out.println(BOLD_COLOR + "\"Drawable Cards\":\t" + RESET_COLOR + "Show the six cards you can choose to draw");
        System.out.println(BOLD_COLOR + "\"Draw\":\t\t\t\t" + RESET_COLOR + "Choose the card you want to draw; you will be asked its number");
        System.out.println("\t\t\t\t\t(Drawing a card will end your turn)");
    }

    public static void clearConsole() {
        System.out.println(System.lineSeparator().repeat(50));
    }

    public CLIBoard getCliBoard() {
        return cliBoard;
    }

    public GameItemsCollection getItemsOwned() {
        return itemsOwned;
    }

    public void printRules() {
        System.out.println(BOLD_COLOR + "COMPONENTS" + RESET_COLOR);
        System.out.println();
        System.out.println("The game is composed of 40 Resource cards, 40 gold cards, 6 starter cards and 16 Objectives.");
        System.out.println("Each card has a front and a back face, both with 4 corners.");
        System.out.println("Corners can be visible or hidden, and if visible can be empty or hold an item.");
        System.out.println("These items are held by the player as long as the symbol is visible.");
        System.out.println("Items are Resources (Plant, Animal, Fungi or Insect), or Objects (Quill, Inkwell or Manuscript).");
        System.out.println("On the back of Resource and Gold cards, there are 4 visible empty corners and 1 permanent Resource.");
        System.out.println("On the back of Starter cards there can be 1 or more permanent Resources.");
        System.out.println("Resource and Gold cards can give points when placed.");
        System.out.println("Gold cards have requirements of Resources needed in the play area to be able to be placed.");
        System.out.println();
        System.out.println();
        System.out.println(BOLD_COLOR + "GAME OVERVIEW" + RESET_COLOR);
        System.out.println();
        System.out.println("Play and place your cards carefully to benefit from the Resources and the Objects to:");
        System.out.println("-- Play cards to win immediate points");
        System.out.println("-- Fulfill endgame Objectives");
        System.out.println("The first player to reach 20 points triggers the end of the game.");
        System.out.println("Do not hesitate to cover and lose Resources to develop your play area.");
        System.out.println();
        System.out.println();
        System.out.println(BOLD_COLOR + "GAME SETUP" + RESET_COLOR);
        System.out.println();
        System.out.println("Each player randomly receives one Starter card.");
        System.out.println("They choose which face of the card they want to show and that face will be played.");
        System.out.println("Each player then receives 2 Resource cards and 1 Gold card.");
        System.out.println("The first two Objectives are common Objectives:");
        System.out.println("-- At the end of the game, all the players may score points if they fulfill the conditions.");
        System.out.println("Each player then receives 2 Objectives, they look at them and choose one of them.");
        System.out.println("This is their secret Objective:");
        System.out.println("-- At the end of game, if you fulfill the conditions you will score the points.");
        System.out.println("The first player is chosen at random.");
        System.out.println();
        System.out.println();
        System.out.println(BOLD_COLOR + "PLAYING THE GAME" + RESET_COLOR);
        System.out.println();
        System.out.println("A game consists of several rounds that players take one after another.");
        System.out.println("In turn, the player must perform the following two actions in order:");
        System.out.println("-- Play a card from their hand");
        System.out.println("-- Draw a card");
        System.out.println();
        System.out.println(BOLD_COLOR + "Play a card from their hand:" + RESET_COLOR);
        System.out.println("The player chooses one of the 3 cards in their hand and places it in their play area,");
        System.out.println("according to the illustration and respecting these 2 rules:");
        System.out.println("Placement rule:");
        System.out.println("The card must cover one or several visible corners of cards already present in their play area.");
        System.out.println("It cannot cover more than one corner of the same card.");
        System.out.println("Only the card already present in the play area may contain the necessary visible corners.");
        System.out.println("If the player does not like the front of the card, they can play it face-down.");
        System.out.println("Gold cards rule:");
        System.out.println("To place the Gold cards, the player must possess the indicated Resources visible in their play area.");
        System.out.println("The Resources must be visible before they place the card, but they may be covered afterwards.");
        System.out.println("Scoring points:");
        System.out.println("If the card placed allows the player to score points, they are immediately added.");
        System.out.println();
        System.out.println(BOLD_COLOR + "Draw a card:" + RESET_COLOR);
        System.out.println("After placing a card in their play area, the player chooses a new card either from the four face-up drawable");
        System.out.println("cards (a new is then revealed to replace the one just taken), or the first card from one of the two decks.");
        System.out.println();
        System.out.println();
        System.out.println(BOLD_COLOR + "END OF GAME" + RESET_COLOR);
        System.out.println();
        System.out.println("The end of the game is triggered when a player reaches 20 points (or more) or if the two decks are empty.");
        System.out.println("Players finish the round and then each have a last turn before the game ends.");
        System.out.println("The points from the Objectives (2 common Objectives + the secret Objective) are added to the points already scored.");
        System.out.println("The player with the most points win the game.");
        System.out.println("In case of a tie, the player with the most Objective points wins.");
        System.out.println("If there is still a tie, the players share the victory.");
        System.out.println();
        System.out.println();
        System.out.println(BOLD_COLOR + "CARD DETAILS" + RESET_COLOR);
        System.out.println();
        System.out.println(BOLD_COLOR + "Items:" + RESET_COLOR);
        System.out.println("Resources:");
        System.out.println(RED_COLOR + "Fungi: " + FUNGI_EMOJI + ", " + GREEN_COLOR + "Plant: " + PLANT_EMOJI + ", " + CYAN_COLOR + "Animal: " + ANIMAL_EMOJI + ", " + PURPLE_COLOR + "Insect: " + INSECT_EMOJI + RESET_COLOR);
        System.out.println("Objects:");
        System.out.println("Quill: " + QUILL_EMOJI + ", Inkwell: " + INKWELL_EMOJI + ", Manuscript: " + MANUSCRIPT_EMOJI);
        System.out.println();
        System.out.println(BOLD_COLOR + "Points:" + RESET_COLOR);
        System.out.println("Resource cards:");
        System.out.println(ONE_EMOJI + ": 1 point");
        System.out.println("Gold cards:");
        System.out.println(THREE_EMOJI + ": 3 points, " + FIVE_EMOJI + ": 5 points");
        System.out.println(ONE_EMOJI + QUILL_EMOJI + ": 1 point per visible Object in the play area of the player, including this card");
        System.out.println("Adding an Object later in the play area does not give the right to win an additional point");
        System.out.println(TWO_EMOJI + CORNER_COVER_EMOJI + ": 2 points per corner covered by this card");
        System.out.println();
        System.out.println(BOLD_COLOR + "Objectives:" + RESET_COLOR);
        System.out.println(TWO_EMOJI + QUILL_EMOJI + QUILL_EMOJI + ": 2 points per pair of identical Objects visible in the play area of the player");
        System.out.println(THREE_EMOJI + QUILL_EMOJI + INKWELL_EMOJI + MANUSCRIPT_EMOJI + ": 3 points per set of 3 different Objects visible in the play area of the player");
        System.out.println(PLANT_EMOJI + PLANT_EMOJI + PLANT_EMOJI + ": 2 points per set of 3 identical Resources visible in the play area of the player");
        System.out.println(TWO_EMOJI + PURPLE_COLOR + " █████ █████ █████" + RESET_COLOR + ": 2 points per identical pattern in the play area of the player");
        System.out.println(THREE_EMOJI + RED_COLOR + " █████ " + CYAN_COLOR + "█████ █████" + RESET_COLOR + ": 3 points per identical pattern in the play area of the player");
        System.out.println("The player must respect the direction and the colors");
        System.out.println("When counting the Objective points, each Resource or Gold card in the play area may only be counted once");
        System.out.println();
    }
}





