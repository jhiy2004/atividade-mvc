/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import controller.ThermometerController;
import model.TemperatureSimulator;
import model.Thermometer;
import view.MainDisplay;
import view.ThermometerDisplay;

/**
 *
 * @author joseyamaoki
 */
public class Main {
    public static void main(String args[]){
        MainDisplay mainDisplay = new MainDisplay();
        
        Thermometer thermometer = new Thermometer(33.0);
        ThermometerDisplay thermometerDisplay = new ThermometerDisplay();
        ThermometerController thermometerController = new ThermometerController(thermometer);
        
        thermometerController.subscribeObserver(thermometerDisplay);
        
        TemperatureSimulator tempIncSimulator = new TemperatureSimulator(thermometerController, true, 200);
        TemperatureSimulator tempDecSimulator = new TemperatureSimulator(thermometerController, false, 500);
        
        Thread t1 = new Thread(tempIncSimulator);
        Thread t2 = new Thread(tempDecSimulator);
        t1.start();
        t2.start();
        
        mainDisplay.run();
        
        tempIncSimulator.stop();
        tempDecSimulator.stop();
    }
}
