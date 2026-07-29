public class PowerThrottled implements SmartDevice{
    SmartDevice wrappedDevice;
    double powerCap;

    public PowerThrottled(SmartDevice device,double cap){
        this.wrappedDevice = device;
        this.powerCap = cap;
    }
    public void activate(){
        wrappedDevice.activate();
    }
    public void deactivate(){
        wrappedDevice.deactivate();

    }
    public double getPowerUsage(){
        double usage = wrappedDevice.getPowerUsage();
        if(usage > powerCap) return powerCap;
        return usage;
    }
    public String getStatus(){
        String temp = "";
        double usage = wrappedDevice.getPowerUsage();
        if(usage > powerCap) temp += "[Power throttled to "+powerCap+"W] ";
        return temp + wrappedDevice.getStatus();
    }
}
