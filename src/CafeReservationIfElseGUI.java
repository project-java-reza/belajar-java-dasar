import java.util.Scanner;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.geometry.Insets;


public class CafeReservationIfElseGUI extends Application {
    private String result = "";

    public void start(Stage primaryStage) {
        primaryStage.setTitle("Cafe 79 Reservation");

        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(25, 25, 25, 25));

        Scene scene = new Scene(grid, 400, 400);
        primaryStage.setScene(scene);

        Label nameLabel = new Label("Please insert your name :");
        TextField nameField = new TextField();

        Label ageLabel = new Label("How old are you ?");
        TextField ageField = new TextField();

        Label genderLabel = new Label("What is Your Gender (male/female)");
        ComboBox<String> genderComboBox = new ComboBox<>();
        genderComboBox.getItems().addAll("Male", "Female");
        genderLabel.setWrapText(true);

        Label appearanceLabel = new Label("How attractive are you (1-10) ?");
        Slider appearanceSlider = new Slider(1, 10, 5);
        appearanceSlider.setBlockIncrement(1);
        appearanceSlider.setShowTickLabels(true);
        appearanceSlider.setShowTickMarks(true);
        appearanceSlider.setMajorTickUnit(1);
        appearanceSlider.setMinorTickCount(0);


        Label moneyLabel = new Label("How much money do you have ? \n");
        TextField moneyField = new TextField();

        Label dayLabel = new Label("What do you want to make a Reservation ?");
        TextField dayField = new TextField();
        dayLabel.setWrapText(true);

        Button submitButton = new Button("Submit");
        submitButton.setOnAction(e -> {

            String name = nameField.getText();
            int age = Integer.parseInt(ageField.getText());
            String gender = genderComboBox.getValue();
            int appearance = (int) appearanceSlider.getValue();
            double money = Double.parseDouble(moneyField.getText());
            String day = dayField.getText();

            String result = "";

            if (day.equalsIgnoreCase("Monday")) {
                if (age >= 20 && age <= 30 && money >= 500) {
                    result = "reservation successfull, you can order on monday. young night";
                } else {
                    result = "sorry, you can't order on monday!!!. because it is for young night";
                }
            } else if (day.equalsIgnoreCase("Tuesday")) {
                if (age >= 31 && age <= 50 && money >= 250) {
                    result = "Reservation Successfull, You can order on Tuesday. Oldest Night";
                } else {
                    result = "Sorry, you can't order On Tuesday!!!. Because it is for Oldest Night";
                }
            } else if (day.equalsIgnoreCase("Wednesday")) {
                if (gender.equalsIgnoreCase("Female") && age >= 20 && age <= 35 && appearance >= 8 && money >= 300) {
                    result = "Reservation Successfull, You can order on Wednesday. Ladiest Night";
                } else {
                    result = "Sorry, you can't order On Wednesday!!!. Because it is for Ladies Night";
                }
            } else if (day.equalsIgnoreCase("Thursday")) {
                if (gender.equalsIgnoreCase("Female") && age >= 21 && age <= 30 && money >= 300 && appearance >= 8) {
                    result = "Reservation Successfull, You can order on Thursday. Party Night for Single";
                } else if (gender.equalsIgnoreCase("Male") && age >= 21 && age <= 30 && money >= 1000) {
                    result = "Reservation Successfull, You can order on Thursday";
                } else {
                    result = "Sorry, you can't order On Thursday!!!. Because it is for Party Night for Single";
                }
            } else if (day.equalsIgnoreCase("Friday")) {
                if (gender.equalsIgnoreCase("Female") && age >= 31 && age <= 45 && money >= 1000) {
                    result = "Reservation Successfull, You can order on Friday. Party Night for Women Night";
                } else if (gender.equalsIgnoreCase("Male") && age >= 21 && age <= 25 && appearance >= 8) {
                    result = "Reservation Successfull, You can order on Friday. Party Night for Women Night";
                } else {
                    result = "Sorry, you can't order On Friday!!!. Because it is for Party Night for Women Night";
                }
            } else if (day.equalsIgnoreCase("Saturday") || day.equalsIgnoreCase("Sunday")) {
                if (age >= 18 && age <= 60 && money >= 100) {
                    result = "Reservation Successfull, You can order on Weekend. Weekend Freedom";
                } else {
                    result = "Sorry, you can't order On Weekend!!!. Because it is for Weekend Freedom";
                }
            }

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setHeaderText(null);
            alert.setContentText(result);
            alert.showAndWait();
        });

        grid.add(nameLabel, 0, 0);
        grid.add(nameField, 1, 0);
        grid.add(ageLabel, 0, 1);
        grid.add(ageField, 1, 1);
        grid.add(genderLabel, 0, 2);
        grid.add(genderComboBox, 1, 2);
        grid.add(appearanceLabel, 0, 3);
        grid.add(appearanceSlider, 1, 3);
        grid.add(moneyLabel, 0, 4);
        grid.add(moneyField, 1, 4);
        grid.add(dayLabel, 0, 5);
        grid.add(dayField, 1, 5);
        grid.add(submitButton, 1, 6);

        scene.getStylesheets().add("./style.css");

        primaryStage.setScene(scene);

        primaryStage.show();
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        launch(args);
    }
}
