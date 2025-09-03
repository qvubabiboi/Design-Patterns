/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.lqv.service;

import com.lqv.pojo.level;
import com.lqv.utils.jdbcConnector;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Quang Vu
 */
public class LevelServices {
    public List<level> getlevel() throws SQLException{
         //Mo ket noi
            Connection Conn = jdbcConnector.getInstance().connect();
            //Truy van
            Statement Stm = Conn.createStatement();
            ResultSet Rs = Stm.executeQuery("SELECT * FROM level");
            List<level> LVL = new ArrayList<>();
            while (Rs.next()) {
                int id = Rs.getInt("id");
                int lvl = Rs.getInt("lvl");
                level Lvl = new level(id, lvl);
                LVL.add(Lvl);
                System.out.printf("%d - %s\n", id, lvl);
            }
            return LVL;
    }
}
