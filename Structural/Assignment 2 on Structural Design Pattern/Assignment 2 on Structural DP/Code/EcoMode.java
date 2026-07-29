import java.util.ArrayList;

public class EcoMode implements SmartDevice{
    Room wrappedRoom;
    double budget;

    public EcoMode(Room room,double powerBudget){
        this.wrappedRoom = room;
        this.budget = powerBudget;
    }

    public void activate(){
        wrappedRoom.activate();
        ArrayList<SmartDevice> devices = wrappedRoom.getSmartDevices();
        
        for(int i = devices.size()-1;i>=0;i--){
            if(wrappedRoom.getPowerUsage() <= budget) break;
            devices.get(i).deactivate();
        }
    }

    public void deactivate(){
        wrappedRoom.deactivate();
    }
    public double getPowerUsage(){
        return wrappedRoom.getPowerUsage();
    }
    public String getStatus(){
        String temp = "";
        temp += "[Eco mode with "+budget+"W budget] ";
        return temp + wrappedRoom.getStatus();
    }
}
