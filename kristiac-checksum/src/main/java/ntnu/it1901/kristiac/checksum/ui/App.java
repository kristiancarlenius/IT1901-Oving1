package ntnu.it1901.kristiac.checksum.ui;

import java.io.IOException;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * JavaFX App.
 */
public class App extends Application {

  private static Scene scene = null;
  private static Controller controller = null;
  
  /**
   * Current scene.
   *
   * @return currently loaded scene
   */
  public static Scene getScene() {
    return scene;
  }

  /**
   * Current controller.
   *
   * @return currently loaded controller
   */
  public static Controller getController() {
    return controller;
  }

  @Override
  public void start(Stage stage) throws IOException {
    loadPrimary();
    stage.setScene(scene);
    stage.setTitle("Checksum calculator");
    stage.show();
  }

  static void loadPrimary() throws IOException {
    scene = new Scene(loadFxml("primary"), 640, 480);
  }

  static void setRoot(String fxml) throws IOException {
    scene.setRoot(loadFxml(fxml));
  }

  private static Parent loadFxml(String fxml) throws IOException {
    FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource(fxml + ".fxml"));
    final Parent root = fxmlLoader.load();
    controller = fxmlLoader.getController();
    return root;
  }

  /**
   * Main method.
   *
   * @param args program arguments
   */
  public static void main(String[] args) {
    launch(args);
  }
}