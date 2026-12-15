/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mis.javafxhsrfare;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class AppHsrFare extends Application {

    private HsrFare fare = new HsrFare();

    @Override
    public void start(Stage primaryStage) {
        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.setHgap(12);
        grid.setVgap(12);
        grid.setPadding(new Insets(24));

        Label titleLabel = new Label("高鐵票價查詢系統");

        ComboBox<String> fromBox = new ComboBox<>(FXCollections.observableArrayList(fare.getStations()));
        ComboBox<String> toBox = new ComboBox<>(FXCollections.observableArrayList(fare.getStations()));
        fromBox.getSelectionModel().select(0);
        toBox.getSelectionModel().select(1);

        CheckBox childCheckBox = new CheckBox("孩童票（半價）");

        TextField countField = new TextField("1");
        countField.setPrefWidth(80);

        Button calcButton = new Button("計算票價");
        Button clearButton = new Button("清除");

        Text unitFareText = new Text("單張票價：-- 元");
        Text totalFareText = new Text("總票價：-- 元");
        Text messageText = new Text("");

        grid.add(titleLabel, 0, 0, 2, 1);
        grid.add(new Label("起點站："), 0, 1);
        grid.add(fromBox, 1, 1);
        grid.add(new Label("終點站："), 0, 2);
        grid.add(toBox, 1, 2);
        grid.add(childCheckBox, 1, 3);
        grid.add(new Label("張數："), 0, 4);
        grid.add(countField, 1, 4);

        HBox buttonBox = new HBox(10, calcButton, clearButton);
        grid.add(buttonBox, 1, 5);

        grid.add(unitFareText, 0, 6, 2, 1);
        grid.add(totalFareText, 0, 7, 2, 1);
        grid.add(messageText, 0, 8, 2, 1);

        calcButton.setOnAction(e -> {
            messageText.setText("");
            int fromIdx = fromBox.getSelectionModel().getSelectedIndex();
            int toIdx = toBox.getSelectionModel().getSelectedIndex();

            if (fromIdx < 0 || toIdx < 0) {
                messageText.setText("請選擇起點與終點站。");
                return;
            }
            if (fromIdx == toIdx) {
                messageText.setText("起點與終點站相同，票價為 0 元。");
            }

            int count;
            try {
                count = Integer.parseInt(countField.getText().trim());
                if (count <= 0) {
                    messageText.setText("張數必須大於 0。");
                    return;
                }
            } catch (NumberFormatException ex) {
                messageText.setText("請輸入有效的整數張數。");
                return;
            }

            boolean isChild = childCheckBox.isSelected();
            fare.setTrip(fromIdx, toIdx);
            int unitFare = fare.getFare(isChild);
            int totalFare = fare.getTotalFare(isChild, count);

            unitFareText.setText("單張票價：" + unitFare + " 元");
            totalFareText.setText("總票價：" + totalFare + " 元");
        });

        clearButton.setOnAction(e -> {
            fromBox.getSelectionModel().select(0);
            toBox.getSelectionModel().select(1);
            childCheckBox.setSelected(false);
            countField.setText("1");
            unitFareText.setText("單張票價：-- 元");
            totalFareText.setText("總票價：-- 元");
            messageText.setText("");
        });

        Scene scene = new Scene(grid, 380, 400);
       java.nio.file.Path cssPath = java.nio.file.Path.of("style.css").toAbsolutePath();
System.out.println("目前尋找的 style.css 路徑：" + cssPath);
if (java.nio.file.Files.exists(cssPath)) {
    scene.getStylesheets().add(cssPath.toUri().toString());
} else {
    System.out.println("找不到 style.css，請把檔案放到上面印出的資料夾裡！");
}
        primaryStage.setTitle("高鐵票價查詢");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}