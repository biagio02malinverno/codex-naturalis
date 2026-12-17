package it.polimi.ingsw.lb03;

import it.polimi.ingsw.lb03.CLI.CLI;
import it.polimi.ingsw.lb03.controllers.Store;
import it.polimi.ingsw.lb03.network.server.ServersHub;
import it.polimi.ingsw.lb03.utils.Logger;

import java.util.Arrays;

/**
 * This class is the entry point of the application.
 * It is used to launch the JavaFX application.
 * <p>
 * For some reason we cannot run the JavaFX application from the main method of the HelloApplication class itself.
 *
 * @see <a href="https://stackoverflow.com/a/58498686/12661017">Stackoverflow</a>
 */
public class Main {
    public static void main(final String[] args) {
        Logger.log.setLogLevel(Logger.LogLevel.DEBUG);

        boolean isServer = Arrays.asList(args).contains("--server");
        boolean isCli = Arrays.asList(args).contains("--cli");
        boolean isGoofy = Arrays.asList(args).contains("--goofy");
        Store.getInstance().setGoofy(isGoofy);

        Store.getInstance().setServerUrl(getServerUrl(args));
        if (isServer) {
            // Run the server
            ServersHub.main(args);
        } else if (isCli) {
            Logger.log.setLogLevel(Logger.LogLevel.ERROR);
            CLI.main(args);
            // Run the CLI application
        } else {
            // Run the GUI application
            Application.main(args);
        }
    }

    public static String getServerUrl(String[] args) {
        String url = "localhost"; // default port
        for (String arg : args) {
            if (arg.startsWith("--server-url=")) {
                url = arg.split("=")[1];
            }
        }

        return url;
    }
}