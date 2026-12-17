module it.polimi.ingsw.lb03 {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.media;
    requires java.desktop; // for AWT


    opens it.polimi.ingsw.lb03 to javafx.fxml;
    exports it.polimi.ingsw.lb03;
    exports it.polimi.ingsw.lb03.controllers;
    opens it.polimi.ingsw.lb03.controllers to javafx.fxml;
}