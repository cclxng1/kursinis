package com.example.test.fxControllers;

import javafx.event.ActionEvent;
import javafx.scene.control.PasswordField;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;

public class UserForm {
    public RadioButton userRadio;
    public RadioButton restaurantRadio;
    public RadioButton driverRadio;
    public RadioButton clientRadio;
    public TextField loginField;
    public PasswordField passwordFields;
    public TextField nameField;
    public TextField surnameField;
    public TextField phoneNumberField;
    public TextField addressField;
    public AnchorPane restaurantinfoPane;

    public void createNewUser() {
    }

    public void disableFields() {
        if(userRadio.isSelected()){
            addressField.setDisable(true);
            restaurantinfoPane.setVisible(false);
            //addressField.setVisible(false);
        }else if(restaurantRadio.isSelected()){
            addressField.setDisable(false);
            restaurantinfoPane.setVisible(true);
        }else if(clientRadio.isSelected()){

        }else {

        }
        }

    }

