package com.lqv.quzzapp;

import com.lqv.utils.myAlert;
import java.io.IOException;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;


public class PrimaryController {

   public void handleQuestionManager (ActionEvent event) throws IOException {
        Scene scene = new Scene (new FXMLLoader(App.class.getResource("questionManager.fxml")).load());
        Stage stage = new Stage();
        stage.setScene(scene);
        stage.setTitle("Quiz App");
        stage.show();
   }
   public void handlePractice (ActionEvent event) throws IOException{
        Scene scene = new Scene (new FXMLLoader(App.class.getResource("practice.fxml")).load());
        Stage stage = new Stage();
        stage.setScene(scene);
        stage.setTitle("Quiz App");
        stage.show();
        
   }
   public void handleTest (ActionEvent event){
        myAlert.getInstane().showMsg("comming soon...");
   }
   public void handleSignUp (ActionEvent event){
        myAlert.getInstane().showMsg("comming soon...");
   }
   public void handleSignIn (ActionEvent event){
        myAlert.getInstane().showMsg("comming soon...");
   }
}
