import java.util.ArrayList;

public class Room implements SmartDevice{
    String name;
    ArrayList<SmartDevice> smartDevices = new ArrayList<SmartDevice>();

    public Room(String name){
        this.name = name;   
    }
    public void addDevice(SmartDevice device){
        smartDevices.add(device);
    }
    public ArrayList<SmartDevice> getSmartDevices(){
        return smartDevices;
    }
    public void activate(){
        for (SmartDevice object : smartDevices) {
            object.activate();
        }
    }
    public void deactivate(){
        for (SmartDevice object : smartDevices) {
            object.deactivate();
        }
    }
    public double getPowerUsage(){
        double powerUsage = 0.0;
        for (SmartDevice object : smartDevices) {
            powerUsage += object.getPowerUsage();
        }
        return powerUsage;
    }
    public String getStatus(){
        String res = "";
        for (SmartDevice object : smartDevices) {
            res += object.getStatus();
            res += " ";
        }
        return res;
    }

    
}
