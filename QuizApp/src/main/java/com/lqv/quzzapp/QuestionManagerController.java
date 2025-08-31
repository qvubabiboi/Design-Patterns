/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package com.lqv.quzzapp;

import com.lqv.pojo.Category;
import com.lqv.pojo.level;
import java.net.URL;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ComboBox;

/**
 * FXML Controller class
 *
 * @author admin
 */
public class QuestionManagerController implements Initializable {
    @FXML private ComboBox<Category> cbCates;
    @FXML private ComboBox<level> cbLevel;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        try {
            //Nap Driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            //Mo ket noi
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost/quizapp", "root", "123456");
            //truy van
            Statement stm = conn.createStatement();
            ResultSet rs = stm.executeQuery("SELECT * FROM category");
            List<Category> cates =new ArrayList<>();
            while (rs.next()){
                int id =rs.getInt("id");
                String name=rs.getString("name");
                Category c = new Category(id, name);
                cates.add(c);
                System.out.printf("%d - %s\n",id,name);
            }
            //dong ket noi
            conn.close();
            //Nap
            this.cbCates.setItems(FXCollections.observableList(cates));
        } catch (ClassNotFoundException | SQLException ex) {
            ex.printStackTrace();
        }   
        
        try {
            //Nap Driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            //Mo ket noi
            Connection Conn = DriverManager.getConnection("jdbc:mysql://localhost/quizapp", "root", "123456");
            //Truy van
            Statement Stm = Conn.createStatement();
            ResultSet Rs = Stm.executeQuery("SELECT * FROM level");
            List<level> LVL = new ArrayList<>();
            while (Rs.next()){
                int id = Rs.getInt("id");
                int lvl = Rs.getInt("lvl");
                level Lvl = new level(id,lvl);
                LVL.add(Lvl);
                System.out.printf("%d - %s\n",id,lvl);
            }
            //dong ket noi
            Conn.close();
            //Nap
             this.cbLevel.setItems(FXCollections.observableList(LVL));
            
        } catch (ClassNotFoundException | SQLException ex) {
            Logger.getLogger(QuestionManagerController.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

}
