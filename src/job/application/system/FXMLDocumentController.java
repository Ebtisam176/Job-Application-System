package job.application.system;

import java.io.*;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.image.*;
import javafx.stage.FileChooser;
import javafx.application.Platform;

public class FXMLDocumentController implements Initializable {

    @FXML private TextField nameField;
    @FXML private TextField addressField;
    @FXML private TextField phoneField;
    
     @FXML private RadioButton singleRadio;
     @FXML private RadioButton marriedRadio;
     @FXML private RadioButton divorcedRadio;
     
    @FXML private DatePicker datePicker;

    @FXML private ListView<String> availableList;
    @FXML private ListView<String> selectedList;

    @FXML private TextArea coverArea;

    @FXML private ImageView imageView;

    @FXML private Slider fontSlider;
    @FXML private ColorPicker colorPicker;

    @FXML private ToggleGroup maritalGroup;

    private File imageFile;

  
    @Override
public void initialize(URL url, ResourceBundle rb) {

    maritalGroup = new ToggleGroup();

    singleRadio.setToggleGroup(maritalGroup);
    marriedRadio.setToggleGroup(maritalGroup);
    divorcedRadio.setToggleGroup(maritalGroup);

    availableList.getItems().addAll("Java", "C++", "HTML", "CSS");

    fontSlider.valueProperty().addListener((obs, oldV, newV) -> {
        coverArea.setStyle("-fx-font-size:" + newV.intValue() + "px;");
    });

    colorPicker.setOnAction(e -> {
        coverArea.setStyle("-fx-control-inner-background: " +
        colorPicker.getValue().toString().replace("0x", "#"));
    });
}
    // IMAGE
    @FXML
    private void uploadImage() {
        FileChooser fc = new FileChooser();
        fc.getExtensionFilters().add(new FileChooser.ExtensionFilter("Images", "*.png", "*.jpg", "*.jpeg"));

        imageFile = fc.showOpenDialog(null);

        if (imageFile != null) {
            imageView.setImage(new Image(imageFile.toURI().toString()));
        }
    }

    // SKILLS
    @FXML
    private void addSkill() {
        String s = availableList.getSelectionModel().getSelectedItem();
        if (s != null) {
            selectedList.getItems().add(s);
            availableList.getItems().remove(s);
        }
    }

    @FXML
    private void removeSkill() {
        String s = selectedList.getSelectionModel().getSelectedItem();
        if (s != null) {
            availableList.getItems().add(s);
            selectedList.getItems().remove(s);
        }
    }

    // COVER LETTER
    @FXML
    private void uploadCover() {
        FileChooser fc = new FileChooser();
        File file = fc.showOpenDialog(null);

        if (file != null) {
            try {
                BufferedReader br = new BufferedReader(new FileReader(file));
                String line, text = "";

                while ((line = br.readLine()) != null) {
                    text += line + "\n";
                }

                coverArea.setText(text);
                br.close();

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    // SAVE
    @FXML
    private void save() {

        if (nameField.getText().isEmpty() ||
            addressField.getText().isEmpty() ||
            phoneField.getText().isEmpty() ||
            datePicker.getValue() == null ||
            selectedList.getItems().isEmpty() ||
            coverArea.getText().isEmpty() ||
            imageFile == null) {

            alert("Fill all fields!");
            return;
        }

        try {
            int r = (int)(Math.random() * 1000);

            FileWriter w = new FileWriter(nameField.getText() + "_" + r + ".txt");

            w.write("Name: " + nameField.getText() + "\n");
            w.write("Address: " + addressField.getText() + "\n");
            w.write("Phone: " + phoneField.getText() + "\n");
            w.write("Date: " + datePicker.getValue() + "\n");
            w.write("Skills: " + selectedList.getItems() + "\n");
            w.write("Cover Letter:\n" + coverArea.getText());

            w.close();

            alert("Saved successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // MENU
    @FXML private void exitApp() { Platform.exit(); }

    @FXML private void about() {
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setContentText("Job Application System\nDeveloper: You");
        a.showAndWait();
    }

    @FXML private void fontArial() { coverArea.setStyle("-fx-font-family: Arial;"); }
    @FXML private void fontTimes() { coverArea.setStyle("-fx-font-family: Times New Roman;"); }
    @FXML private void fontSmall() { coverArea.setStyle("-fx-font-size: 12px;"); }
    @FXML private void fontLarge() { coverArea.setStyle("-fx-font-size: 20px;"); }
    @FXML private void fontBold() { coverArea.setStyle("-fx-font-weight: bold;"); }
    @FXML private void fontItalic() { coverArea.setStyle("-fx-font-style: italic;"); }

    private void alert(String msg) {
        Alert a = new Alert(Alert.AlertType.ERROR);
        a.setContentText(msg);
        a.showAndWait();
    }
}