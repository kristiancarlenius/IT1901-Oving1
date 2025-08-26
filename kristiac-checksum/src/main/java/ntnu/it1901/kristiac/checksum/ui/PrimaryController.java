package ntnu.it1901.kristiac.checksum.ui;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;
import javafx.application.Platform;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.StringProperty;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.FileChooser;
import ntnu.it1901.core.kristiac.checksum.Context;
import ntnu.it1901.core.kristiac.checksum.FileEntry;

/**
 * Initial view controller.
 */
public class PrimaryController implements Controller, Initializable {

  // #region fields
  private String initialDirectory = null;
  FileChooser fileChooser = new FileChooser();

  private static Image refreshImage; 

  private static Image loadImage;
  
  static {
    try {
      refreshImage = new Image(new FileInputStream(
             new File("src/main/resources/ntnu/it1901/ui/refresh.png").getAbsolutePath()));
      loadImage = new Image(new FileInputStream(
            new File("src/main/resources/ntnu/it1901/ui/load.png").getAbsolutePath()));  
    } catch (Exception e) {
      e.printStackTrace();
    }
  }


  /**
   * Table view with the processed files.
   */
  @FXML
  TableView<FileEntry> filesTable;

  /**
   * Column displaying the file name.
   */
  @FXML
  TableColumn<FileEntry, String> fileColumn;

  /**
   * Column displaying the file size.
   */
  @FXML
  TableColumn<FileEntry, String> fileSizeColumn;

  /**
   * Column displaying the MD5 hash.
   */
  @FXML
  TableColumn<FileEntry, StringProperty> md5hashColumn;

  /**
   * Column displaying the SHA 256 hash.
   */
  @FXML
  TableColumn<FileEntry, StringProperty> sha256hashColumn;

  /**
   * Column displaying the progress.
   */
  @FXML
  TableColumn<FileEntry, IntegerProperty> progressColumn;

  /**
   * Column displaying the full file path.
   */
  @FXML
  TableColumn<FileEntry, String> absolutePath;

  /**
   * Button that opens the file chooser.
   * loading multiple files for processing
   */
  @FXML
  Button chooseButton;

  /**
   * Button that refreshes the view.
   */
  @FXML
  Button refreshButton;

  @FXML
  Button primaryButton;

  @FXML
  Button copyButton;

  // #endregion

  // #region listeners
  @FXML
  private void refreshTable() {
    filesTable.refresh();
  }

  @FXML
  private void switchToSecondary() throws IOException {
    App.setRoot("secondary");
  }

  @FXML
  private void copyToClipboard() {
    //TODO: copy selected item info to clipboard as text
    // include Full path, MD5, SHA256, Size in bytes, Human readable size
    // one property per line:  property: value

    
  }

  @FXML
  private void chooseFiles() throws IOException {
    if (initialDirectory == null) {
      File file = new File("src/test/resources/it1901/");
      if (file.exists()) {
        initialDirectory = file.getAbsolutePath();
        fileChooser.setInitialDirectory(new File(initialDirectory));
      } else {
        file = new File("javafx-app/src/test/resources/it1901/");
        if (file.exists()) {
          initialDirectory = file.getAbsolutePath();
          fileChooser.setInitialDirectory(new File(initialDirectory));
        }
      }
    }

    List<File> selectedFilesList = fileChooser.showOpenMultipleDialog(
                                                  chooseButton.getScene().getWindow());

    loadSelectedFiles(selectedFilesList);
  }

  private void loadSelectedFiles(List<File> selectedFilesList) {
    List<FileEntry> items;
    if (selectedFilesList != null) {
      items = new ArrayList<>();
      for (File file : selectedFilesList) {
        FileEntry fe = new FileEntry(file);
        items.add(fe);

        addChangeListeners(fe);
      }
      this.filesTable.getItems().addAll(items);
      Context.getInstance().setItems(new ArrayList<FileEntry>(this.filesTable.getItems()));
    }
  }

  private void addChangeListeners(FileEntry fe) {
    fe.md5Property().addListener(new ChangeListener<String>() {

      @Override
      public void changed(ObservableValue<? extends String> observable, String oldValue,
          String newValue) {
        filesTable.refresh();
      }
    });

    fe.sha256Property().addListener(new ChangeListener<String>() {

      @Override
      public void changed(ObservableValue<? extends String> observable, String oldValue,
          String newValue) {
        filesTable.refresh();
      }

    });

    fe.progressProperty().addListener(new ChangeListener<Number>() {

      @Override
      public void changed(ObservableValue<? extends Number> observable, Number oldValue,
          Number newValue) {
        filesTable.refresh();
      }

    });
  }

  // #endregion

  @Override
  public void initialize(URL location, ResourceBundle resources) {
    fileColumn.setCellValueFactory(
                    new PropertyValueFactory<FileEntry, String>("fileName"));
    md5hashColumn.setCellValueFactory(
                    new PropertyValueFactory<FileEntry, StringProperty>("md5Hash"));
    sha256hashColumn.setCellValueFactory(
                    new PropertyValueFactory<FileEntry, StringProperty>("sha256Hash"));
    fileSizeColumn.setCellValueFactory(
                    new PropertyValueFactory<FileEntry, String>("displayfileSize"));
    progressColumn.setCellValueFactory(
                    new PropertyValueFactory<FileEntry, IntegerProperty>("progress"));
    absolutePath.setCellValueFactory(
                    new PropertyValueFactory<FileEntry, String>("absolutePath"));
   

    filesTable.getItems().addAll(Context.getInstance().getItems());
    if (Context.getInstance().getSelectedEntry() != null) {
      Platform.runLater(() -> {
        filesTable.requestFocus();
        filesTable.getSelectionModel().select(Context.getInstance().getSelectedEntry());
        filesTable.getFocusModel().focus(filesTable.getSelectionModel().getSelectedIndex());
      });
    }

    filesTable.getSelectionModel()
              .selectedItemProperty()
              .addListener((obs, oldSelection, newSelection) -> {
                primaryButton.setDisable((newSelection == null));
                copyButton.setDisable((newSelection == null));
                Context.getInstance().setSelectedEntry(newSelection);
              });

    primaryButton.setDisable(filesTable.getSelectionModel().getSelectedItem() == null);
    copyButton.setDisable(filesTable.getSelectionModel().getSelectedItem() == null);

    refreshButton.setGraphic(new ImageView(refreshImage));
    chooseButton.setGraphic(new ImageView(loadImage));
  }
}
