/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.lqv.utils;
import javafx.scene.control.Alert;

/**
 *
 * @author admin
 */
public class myAlert {
    private static myAlert instance;
    private final Alert alert;
    private myAlert() {
    this.alert = new Alert(Alert.AlertType.INFORMATION);
    this.alert.setHeaderText("Quiz App");
    
}
    public static myAlert getInstane(){
        if (instance == null){
            instance= new myAlert();
        }
            return instance;
       
    }
    public void showMsg(String msg){
        this.alert.setContentText(msg);
        this.alert.showAndWait();
    }
}
