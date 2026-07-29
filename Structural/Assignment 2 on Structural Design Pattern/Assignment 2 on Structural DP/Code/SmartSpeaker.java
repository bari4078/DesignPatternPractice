public class SmartSpeaker implements SmartDevice{
    private boolean isOn = false;
    public void activate(){
        isOn = true;
    }
    public void deactivate(){
        isOn = false;
    }
    public double getPowerUsage(){
        return isOn ? 5.0 : 0.0;
    }
    public String getStatus(){
        if(isOn){
            return "[Speaker: ON]";
        }
        else{
            return "[Speaker: Off]";
        }
    }
}
