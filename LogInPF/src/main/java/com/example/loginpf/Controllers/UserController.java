package com.example.loginpf.Controllers;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;

import java.net.URL;
import java.util.ResourceBundle;

public class UserController implements Initializable {

    @FXML
    private AnchorPane userPane;

    @FXML
    private Label lblMessage;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        System.out.println("UserController inicializado correctamente");

        if (lblMessage != null) {
            lblMessage.setText("¡Bienvenido a SAD Bank!");
        }
    }

    public void setUserInfo(String userName, String userType) {
        if (lblMessage != null) {
            lblMessage.setText("¡Bienvenido " + userName + "! \nTipo de usuario: " + userType);
        }
    }
}