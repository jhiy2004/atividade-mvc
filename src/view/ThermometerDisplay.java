/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;

import model.ThermometerObserver;

/**
 *
 * @author joseyamaoki
 */
public class ThermometerDisplay implements ThermometerObserver {    
    @Override
    public void update(double oldTemp, double newTemp){
        if(oldTemp > newTemp){
            System.out.println("Temperature went DOWN: " + oldTemp + "°C -> " + newTemp + "°C");
        }else if(oldTemp < newTemp){
            System.out.println("Temperature went UP: " + oldTemp + "°C -> " + newTemp + "°C");
        }else{
            System.out.println("Temperature unchanged: " + oldTemp + "°C -> " + newTemp + "°C");
        }
    }
}
