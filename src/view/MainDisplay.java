/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;

/**
 *
 * @author joseyamaoki
 */
public class MainDisplay {
    private boolean running;
    
    public MainDisplay(){
        this.running = true;
    }
    
    public void stop(){
        this.running = false;
    }
    
    public void run(){
        while(running){
            System.out.println("====== Showing other infos ======");
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("Main thread interrupted!");
                break;
            }
        }
    }
}
