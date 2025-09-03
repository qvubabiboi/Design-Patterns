/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package com.lqv.quzzapp;

import com.lqv.pojo.Category;
import com.lqv.pojo.level;
import com.lqv.service.CategoryServices;
import com.lqv.service.LevelServices;
import com.lqv.utils.jdbcConnector;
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

    @FXML
    private ComboBox<Category> cbCates;
    @FXML
    private ComboBox<level> cbLevel;
    private static final CategoryServices cateService=new CategoryServices();
    private static final LevelServices levelService = new LevelServices();
    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        try {
            this.cbCates.setItems(FXCollections.observableList(cateService.getCates()));
        } catch (SQLException ex) {
            ex.printStackTrace();
        }

        try {
          
            this.cbLevel.setItems(FXCollections.observableList(levelService.getlevel()));

        } catch ( SQLException ex) {
            Logger.getLogger(QuestionManagerController.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

}
