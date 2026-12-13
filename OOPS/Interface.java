package OOPS;

import java.util.*;

interface Switchable{
    void turnOn();
    void turnOff();
}

interface Connectable{
    void connectToWifi(String network);
}

interface Adjustable{
    void adjustLevel(int level);
}

class SmartLight implements Switchable , Adjustable{
    
    public void turnOff(){
        System.out.println("SmartLight turning OFF....");
    }
    public void turnOn(){
        System.out.println("SmartLight turning ON....");
    }
    public void adjustLevel(int level){
        System.out.println("SmartLight Level is: " + level);
    }
}

class SmartFan implements Switchable , Adjustable{
    public void turnOff(){
        System.out.println("SmartFan is turning OFF..");
    }
    public  void turnOn(){
        System.out.println("SmartFan is turning ON...");
    }
    
    public void adjustLevel(int level){
        System.out.println("SmartFan rotating Level is: " + level);
    }
}

class SmartTV implements Switchable , Adjustable , Connectable{
    public void turnOff(){
        System.out.println("SmartTV is truning off..");
    }
    public void turnOn(){
        System.out.println("SmartTV is turning ON..");
    }
    
    public void adjustLevel(int level){
        System.out.println("Level of SmartTV volume is: " + level);
    }
    public void connectToWifi(String network){
        System.out.println("SmartTV is connect to wifi having networkID: " + network);
    }
}

public class Interface {
    public static void main(String[] args) {
        SmartLight l = new SmartLight();
        SmartFan f = new SmartFan();
        SmartTV tv = new SmartTV();

        l.turnOff();
        l.turnOn();
        l.adjustLevel(3);

        f.turnOff();
        f.turnOn();
        f.adjustLevel(5);

        tv.turnOn();
        tv.turnOff();
        tv.adjustLevel(7);
        tv.connectToWifi("ABC123");
        
        System.out.println();
        System.out.println();
        
        List<Switchable>arr = new ArrayList<>();
        arr.add(f);
        arr.add(l);
        arr.add(tv);
        
        for(Switchable s : arr){
            s.turnOff();
            s.turnOn();
        }
    }
}
