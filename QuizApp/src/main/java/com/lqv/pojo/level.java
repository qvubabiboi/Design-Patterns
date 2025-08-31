/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.lqv.pojo;

import lombok.Getter;
import lombok.Setter;

/**
 *
 * @author Quang Vu
 */
@Getter
@Setter
public class level {
    private int id;
    private int lvl;

    public level(int id, int lvl) {
        this.id = id;
        this.lvl = lvl;
    }

    @Override
    public String toString() {
        return Integer.toString(lvl); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/OverriddenMethodBody
    }
    
}
