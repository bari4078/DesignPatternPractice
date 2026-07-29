import java.util.ArrayList;

public class Home implements SmartDevice{
    String name;
    ArrayList<SmartDevice> SmartDevices = new ArrayList<SmartDevice>();

    public Home(String name){
        this.name = name;   
    }
    public void addRoom(SmartDevice device){
        SmartDevices.add(device);
    }
    public void addDevice(SmartDevice device){
        SmartDevices.add(device);
    }
    public ArrayList<SmartDevice> getSmartDevices(){
        return SmartDevices;
    }
    public void activate(){
        for (SmartDevice object : SmartDevices) {
            object.activate();
        }
    }
    public void deactivate(){
        for (SmartDevice object : SmartDevices) {
            object.deactivate();
        }
    }
    public double getPowerUsage(){
        double powerUsage = 0.0;
        for (SmartDevice object : SmartDevices) {
            powerUsage += object.getPowerUsage();
        }
        return powerUsage;
    }
    public String getStatus(){
        String res = "";
        for (SmartDevice object : SmartDevices) {
            res += object.getStatus();
            res += " ";
        }
        return res;
    }
}
