package com.example.courseprifs.fxControllers;

import com.example.courseprifs.HelloApplication;
import com.example.courseprifs.model.User;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Scanner;

public class Login {
    @FXML
    public TextField loginField;
    @FXML
    public PasswordField passwordField;
    //kai užkrauna formą, reikės atverti susijungimą su DB
    public void validateAndLogin() throws IOException {
//        System.out.println("Enter login");
//        Scanner scanner = null;
//        var userLogin = scanner.nextLine();
//        for(User u : zmogus.getAllSystemUsers()) {
//            if(u.getLogin().equals(userLogin)) {
//                System.out.println(u);
//            }

 //       User user1 = zmogus.getAllSystemUsers().stream().filter(u -> u.getLogin().equals(userLogin)).findFirst().orElse(null);


        //Patikrinti ar toks vartotojas yra duomenų bazėje

        //Sakykime mums pasisekė ir vartotojas egzistuoja

        FXMLLoader loader = new FXMLLoader(HelloApplication.class.getResource("Login.fxml"));
        Stage stage = (Stage) loginField.getScene().getWindow();
        Scene scene = new Scene(loader.load());
        stage.setScene(scene);
        stage.show();
    }

    public void registerNewUser() {
        //atidaryti user form
    }
}
