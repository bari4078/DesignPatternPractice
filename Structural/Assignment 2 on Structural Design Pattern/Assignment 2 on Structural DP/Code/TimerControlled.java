public class TimerControlled implements SmartDevice{
    SmartDevice wrappedDevice;
    int timerSeconds;
    boolean timerRunning = false;

    public TimerControlled(SmartDevice device, int timer){
        wrappedDevice = device;
        timerSeconds = timer;
    }
    public void activate(){
        wrappedDevice.activate();
        timerRunning = true;
    }
    public void deactivate(){
        wrappedDevice.deactivate();
        timerRunning = false;
    }
    public void simulateTimerExpiry(){
        if(timerRunning) deactivate();
    }
    public double getPowerUsage(){
        return wrappedDevice.getPowerUsage();
    }
    public String getStatus(){
        String temp = "";
        if(timerRunning) temp += "auto-off in "+timerSeconds+"Seconds";
        return wrappedDevice.getStatus() + temp;
    }
}
