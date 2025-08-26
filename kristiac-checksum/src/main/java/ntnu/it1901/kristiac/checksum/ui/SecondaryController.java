package ntnu.it1901.kristiac.checksum.ui;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import ntnu.it1901.core.kristiac.checksum.Context;
import ntnu.it1901.core.kristiac.checksum.FileEntry;

/**
 * Controller for detail view.
 */
public class SecondaryController implements Controller, Initializable {

  private FileEntry fileEntry;

  private static Image okImage; 

  private static Image failImage;
  
  static {
    try {
      okImage = new Image(new FileInputStream(
             new File("src/main/resources/ntnu/it1901/ui/ok.png").getAbsolutePath()));
      failImage = new Image(new FileInputStream(
            new File("src/main/resources/ntnu/it1901/ui/fail.png").getAbsolutePath()));  
    } catch (Exception e) {
      e.printStackTrace();
    }
  }
  
  @FXML
  Label lblTitleFileName;

  @FXML
  Label lblFilename;

  @FXML
  Label lblAbsolutePath;
  
  @FXML
  Label lblSizeBytes;
  
  @FXML
  Label lblSizeHuman;
              
  @FXML
  Label lblMd5;
  
  @FXML
  TextField txtExpectedMd5;

  @FXML
  ImageView imgMd5Status;

  @FXML
  Label lblSha256;

  @FXML
  TextField txtExpectedSha256;

  @FXML
  ImageView imgSha256Status;


  @FXML
  private void switchToPrimary() throws IOException {
    App.setRoot("primary");
  }

  @Override
  public void initialize(URL location, ResourceBundle resources) {
    if ((fileEntry = Context.getInstance().getSelectedEntry()) != null) {
      lblTitleFileName.setText(fileEntry.getFileName());
      lblFilename.setText(fileEntry.getFileName());
      lblAbsolutePath.setText(fileEntry.getAbsolutePath());
      lblMd5.setText(fileEntry.getMd5Hash());
      lblSha256.setText(fileEntry.getSha256Hash());
      lblSizeBytes.setText(fileEntry.getFileSize().toString());
      lblSizeHuman.setText(fileEntry.getDisplayfileSize());
    }

    txtExpectedMd5.textProperty().addListener(new ChangeListener<String>() {
        @Override
        public void changed(ObservableValue<? extends String> observable,
                String oldValue, String newValue) {
            //TODO: imgMd5Status - show ok icon on correct, fail icon on incorrect
            // hide image on empty

        }
    });
    
    txtExpectedSha256.textProperty().addListener(new ChangeListener<String>() {
        @Override
        public void changed(ObservableValue<? extends String> observable,
                String oldValue, String newValue) {
            //TODO: imgSha256Status - show ok icon on correct, fail icon on incorrect
            // hide image on empty
        }
    });

  }

    
}