import java.util.*;
public class GuestMode implements SmartDevice{
    Room wrappedRoom;
    Set<Class<?>> allowedTypes;

    public GuestMode(Room room, Set<Class<?>> allowed){
        this.wrappedRoom = room;
        allowedTypes = allowed;
    }

    private Class<?> getBaseType(SmartDevice device){
        if(device instanceof AccessRestricted)
            return getBaseType(((AccessRestricted) device).wrappedDevice);
        if(device instanceof TimerControlled)
            return getBaseType(((TimerControlled) device).wrappedDevice);
        if(device instanceof PowerThrottled)
            return getBaseType(((PowerThrottled) device).wrappedDevice);
        return device.getClass();
    }
    
    public void activate(){
        ArrayList<SmartDevice> devices = wrappedRoom.getSmartDevices();
        for(SmartDevice device: devices){
            if(allowedTypes.contains(getBaseType(device)))
                device.activate();
        }
    }
    public void deactivate(){
        wrappedRoom.deactivate();
    }

    public double getPowerUsage(){
        ArrayList<SmartDevice> devices = wrappedRoom.getSmartDevices();
        double usage = 0.0;
        for(SmartDevice device: devices){
            if(allowedTypes.contains(getBaseType(device)))
                usage += device.getPowerUsage();
        }
        return usage;
    }

    public String getStatus(){
        ArrayList<SmartDevice> devices = wrappedRoom.getSmartDevices();
        String out = "";
        for(SmartDevice device: devices){
            out += device.getStatus();
            if(!allowedTypes.contains(getBaseType(device)))
                out += " [guest-restricted]";
            out += " ";
        }
        return out;
    }
}