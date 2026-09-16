interface SmartHomeMediator{
    public void notify(Component sender, String event);
}


class CentralHub implements SmartHomeMediator{
    private AutoBlinds blinds;
    private AC ac;
    private LightSensor sensor;

    public void setAc(AC ac) {
        this.ac = ac;
    }

    public void setSensor(LightSensor sensor) {
        this.sensor = sensor;
    }



    public void setBlinds(AutoBlinds blinds) {
        this.blinds = blinds;
    }



    public void notify(Component sender,String event){
        if("Bright Light".equalsIgnoreCase(event)){
            System.out.println("Hub: received bright light notification");
            blinds.closeBlinds();
        }
        else if("Blinds closed".equals(event)){
            System.out.println("Hub: blinds cloesd notif");
            ac.turnOn();
        }
    }
}

abstract class Component{
    protected SmartHomeMediator mediator;

    public Component(SmartHomeMediator mediator){
        this.mediator = mediator;
    }
}

class LightSensor extends Component{
    public LightSensor(SmartHomeMediator mediator){
        super(mediator);
    }

    public void detectHighBrightness(){
        System.out.println("Light sensor detected high brightness");
        super.mediator.notify(this,"Bright Light");
    }    


}

class AutoBlinds extends Component{
    public AutoBlinds(SmartHomeMediator mediator){
        super(mediator);
    }

    public void closeBlinds(){
        System.out.println("Blinds are closing");
        super.mediator.notify(this, "Blinds closed");
    }   

    
}


class AC extends Component{
    public AC(SmartHomeMediator mediator){
        super(mediator);
    }

    public void turnOn(){
        System.out.println("AC is on");
        super.mediator.notify(this, "AC on");
    }   
 
}

class Main{
    public static void main(String[] args) {
        CentralHub hub = new CentralHub();
        AC myAc = new AC(hub);
        AutoBlinds blinds = new AutoBlinds(hub);
        LightSensor sensor = new LightSensor(hub);

        hub.setAc(myAc);
        hub.setBlinds(blinds);
        hub.setSensor(sensor);

        sensor.detectHighBrightness();
    }
}