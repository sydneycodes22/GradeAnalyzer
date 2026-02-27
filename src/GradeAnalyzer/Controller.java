package GradeAnalyzer;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import java.nio.file.Path;
import java.util.Map;

public class Controller {

    @FXML 
    private TextField fileField;
    @FXML 
    private Label meanLabel;
    @FXML 
    private Label stdLabel;

    @FXML 
    private Label gradeALabel;
    @FXML 
    private Label gradeBLabel;
    @FXML 
    private Label gradeCLabel;
    @FXML 
    private Label gradeDLabel;
    @FXML 
    private Label gradeFLabel;

    @FXML 
    private ListView<String> listView;

    private final GradeAnalyzer gradeAnalyzer = new GradeAnalyzer();

    @FXML
    private void handleLoadAndAnalyze() {
        try {
            gradeAnalyzer.loadFile(Path.of(fileField.getText().trim()));

            double m = gradeAnalyzer.getMean();
            double s = gradeAnalyzer.getStandardDeviation();

            meanLabel.setText(String.format("%.2f", m));
            stdLabel.setText(String.format("%.2f", s));

            Map<String, Long> dist = gradeAnalyzer.getDistribution();
            gradeALabel.setText("" + dist.getOrDefault("A", 0L));
            gradeBLabel.setText("" + dist.getOrDefault("B", 0L));
            gradeCLabel.setText("" + dist.getOrDefault("C", 0L));
            gradeDLabel.setText("" + dist.getOrDefault("D", 0L));
            gradeFLabel.setText("" + dist.getOrDefault("F", 0L));

            listView.getItems().clear();
            for (double score : gradeAnalyzer.getGrades()) {
                listView.getItems().add(String.format("%.2f  ->  %s", score, gradeAnalyzer.getLetterGrade(score)));
            }

        } catch (Exception e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText("Could not read grades file");
            alert.setContentText(e.getMessage());
            alert.showAndWait();
        }
    }
}