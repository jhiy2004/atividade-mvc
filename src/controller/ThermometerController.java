/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import model.Thermometer;
import model.ThermometerObserver;

/**
 *
 * @author joseyamaoki
 */
public class ThermometerController {
    private final Thermometer thermometer;

    public ThermometerController(Thermometer thermometer) {
        this.thermometer = thermometer;
    }

    public void increaseTempOneCelsius() {
        this.thermometer.increaseTempOneCelsius();
    }

    public void decreaseTempOneCelsius() {
        this.thermometer.decreaseTempOneCelsius();
    }
    
    public void subscribeObserver(ThermometerObserver obs){
        this.thermometer.subscribeObserver(obs);
    }
    
    public void unsubscribeObserver(ThermometerObserver obs){
        this.thermometer.unsubscribeObserver(obs);
    }
}
