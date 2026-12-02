package hu.szatomi.sqlrunner;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class MainApplication extends Application {
    private MainController controller;

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader loader = new FXMLLoader(MainApplication.class.getResource("main-view.fxml"));
        stage.setScene(new Scene(loader.load(), 800, 660));
        controller = loader.getController();
        stage.setTitle("SQL Runner");
        stage.show();
    }

    @Override
    public void stop() {
        controller.close();
    }
}
