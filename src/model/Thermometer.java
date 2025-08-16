/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author joseyamaoki
 */
public class Thermometer {
    private double temp;
    private final List<ThermometerObserver> observers;
    
    public Thermometer(double temp){
        this.temp = temp;
        this.observers = new ArrayList();
    }
    
    public void increaseTempOneCelsius(){
        double oldTemp = this.temp;
        this.temp += 1.0;
        notifyObservers(oldTemp, this.temp);
    }
    
    public void decreaseTempOneCelsius(){
        double oldTemp = this.temp;
        this.temp -= 1.0;
        notifyObservers(oldTemp, this.temp);
    }
    
    public void subscribeObserver(ThermometerObserver obs){
        this.observers.add(obs);
    }
    
    public void unsubscribeObserver(ThermometerObserver obs){
        this.observers.remove(obs);
    }
    
    public void notifyObservers(double oldTemp, double newTemp){
        for(ThermometerObserver obs : this.observers){
            obs.update(oldTemp, newTemp);
        }
    }
}
