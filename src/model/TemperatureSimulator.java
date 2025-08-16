/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import controller.ThermometerController;

/**
 *
 * @author joseyamaoki
 */
public class TemperatureSimulator implements Runnable{
    private final ThermometerController controller;
    private final long intervalMillis;
    private final boolean increase;
    private boolean running = true;

    public TemperatureSimulator(ThermometerController controller, boolean increase, long intervalMillis){
        this.controller = controller;
        this.intervalMillis = intervalMillis;
        this.increase = increase;
    }
    
    public void stop(){
        this.running = false;
    }
    
    @Override
    public void run() {
        while(running){
            if(increase){
                controller.increaseTempOneCelsius();
            }else{
                controller.decreaseTempOneCelsius();
            }
            
            try{
                Thread.sleep(this.intervalMillis);
            } catch(InterruptedException e){
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}
