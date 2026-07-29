interface SmartDevice{
    public void turnOn();
    public void turnOff();
}

class SmartLight implements SmartDevice{
    public void turnOn(){

    }
    public void turnOff(){}
}

class SmartFan implements SmartDevice{
    public void turnOn(){

    }
    public void turnOff(){}
}
class SmartAC implements SmartDevice{
    public void turnOn(){

    }
    public void turnOff(){}
}

class OldSmartBulb{
    public void powerOn(){}
    public void powerOff(){}

}

class LegacyHeater{
    public void startHeating(){}
    public void stopHeating(){}
}

class OldSmartBulbAdapter implements SmartDevice{
    OldSmartBulb oldSmartBulb;
    public OldSmartBulbAdapter(OldSmartBulb bulb){
        oldSmartBulb = bulb;
    }

    public void turnOn(){
        oldSmartBulb.powerOn();
    }
    public void turnOff(){
        oldSmartBulb.powerOff();
    }
}

class Demo{
    public static void main(String[] args) {
        OldSmartBulb oldBulb = new OldSmartBulb();
        SmartDevice adaptedBulb = new OldSmartBulbAdapter(oldBulb);

        adaptedBulb.turnOn();
        adaptedBulb.turnOff();
    }
}