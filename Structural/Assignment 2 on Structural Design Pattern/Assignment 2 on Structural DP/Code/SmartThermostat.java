public class SmartThermostat implements SmartDevice{
    private boolean isOn = false;
    public void activate(){
        isOn = true;
    }
    public void deactivate(){

        isOn = false;
    }
    public double getPowerUsage(){
        if(!isOn) return 0.0;
        return 150.0;
    }
    public String getStatus(){
        if(isOn){
            return "[Thermostat: ON]";
        }
        else{
            return "[Thermostat: Off]";
        }
    }
}
