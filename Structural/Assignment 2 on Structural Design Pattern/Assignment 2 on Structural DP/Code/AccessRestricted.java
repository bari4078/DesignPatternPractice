public class AccessRestricted implements SmartDevice{
    SmartDevice wrappedDevice;
    int pin;
    boolean isLocked;

    public AccessRestricted(SmartDevice device, int pin){
        this.wrappedDevice = device;
        this.pin = pin;
        isLocked = true;
    }
    public void unlock(int pinInput){
        if(pinInput == pin){
            isLocked = false;
        }
    }
    public void activate(){
        if(!isLocked){
            wrappedDevice.activate();
        }
    }
    public void deactivate(){
        if(!isLocked) wrappedDevice.deactivate();
    }
    public double getPowerUsage(){
        return wrappedDevice.getPowerUsage();
    }
    public String getStatus(){
        String temp="";
        if(isLocked) temp += "[Locked] *";
        
        return temp + wrappedDevice.getStatus();
    }
}
