package org.example.screen;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.util.StringConverter;
import org.example.enteties.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Random;

public class UserAddController {
    @FXML
    private TextField usernameAdd;
    @FXML
    private TextField emailAdd;
    @FXML
    private TextField passwordAdd;
    @FXML
    private TextField phoneAdd;
    @FXML
    private Button addBtn;

    @FXML
    public void intialize(){

    }

    public void addUser() {
        if(usernameAdd.getText().isEmpty()
                || passwordAdd.getText().isEmpty()
                || (emailAdd.getText().isEmpty()
                && phoneAdd.getText().isEmpty())){
            new Alert(Alert.AlertType.WARNING,
                    "Please fill all the fields").showAndWait();
            return;
        }
        String username = usernameAdd.getText();
        String password = passwordAdd.getText();
        String email =null;
        if(!emailAdd.getText().isEmpty()){
            email = emailAdd.getText();
        }
        String phone=null;
        if(!phoneAdd.getText().isEmpty()){
            phone = phoneAdd.getText();
        }
        List<User> list = JsonUserReader.readUsers();
        if (list == null) {
            list = new java.util.ArrayList<>();
        }

        Random r =new Random();
        int i;
        while(true){
            int yes=0;
            i=r.nextInt(1000);
            for (int j=0; j<list.size(); j++){
                if(list.get(j).getId()!=i){
                    yes=1;
                    break;
                }
            }
            if(yes==0){
                break;
            }
        }

        User newUser = new User.UserBuilder(i, username, password).email(email).phone(phone).build();

        list.add(newUser);

        try {
            JsonUserWriter.writeUsers(list);
            new Alert(Alert.AlertType.INFORMATION, "User added successfully!").showAndWait();

            usernameAdd.clear();
            passwordAdd.clear();
            emailAdd.clear();
            phoneAdd.clear();

        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Failed to save user.json: " + e.getMessage()).showAndWait();
        }

    }
}
