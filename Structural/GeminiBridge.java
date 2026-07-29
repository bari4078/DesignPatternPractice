interface Device{
    public void turnOn();
    public void turnOff();
    public void adjustIntensity(double d);
}

class SmartTV implements Device{
    public void turnOn(){
        System.out.println("SmartTV is On");
    }
    public void turnOff(){
        System.out.println("SmartTV is OFF");
    }
    public void adjustIntensity(double d){
        System.out.println("SmartTV Volume set to "+ d+"%.");
    }
}

class SmartAC implements Device{
    public void turnOn(){
        System.out.println("SmartAC is On");
    }
    public void turnOff(){
        System.out.println("SmartAC is OFF");
    }
    public void adjustIntensity(double d){
        System.out.println("SmartAC Cooling set to "+ d+"%.");
    }
}

abstract class Controller{
    Device d;
    public Controller(Device d){
        this.d = d;
    }

    public void powerOn(){
        d.turnOn();
    }
    public void powerOff(){
        d.turnOff();
    }
    public void adjustIntensity(double intensity){
        d.adjustIntensity(intensity);
    }
}

class BasicController extends Controller{
    public BasicController(Device dv){
        super(dv);
    }

    public void powerOn(){
        super.powerOn();
    }
    public void powerOff(){super.powerOff();}
}

class VoiceController extends Controller{
    public VoiceController(Device dv){
        super(dv);
    }

    public void powerOn(){
        super.powerOn();
    }
    public void powerOff(){super.powerOff();}
    public void maxPower(){
        System.out.println("Voice Assistant: Pushing device to maximum capacity!");
        super.adjustIntensity(100);
    }
}


class Main {
    public static void main(String[] args) {
        
        // Setup Devices
        Device tv = new SmartTV();
        Device ac = new SmartAC();

        // 1. Control TV with Basic Controller
        Controller basicController = new BasicController(tv);
        System.out.println("--- Basic TV Controller ---");
        basicController.powerOn();
        basicController.adjustIntensity(50); // Sets volume to 50
        
        // 2. Control AC with Voice Controller
        VoiceController alexa = new VoiceController(ac);
        System.out.println("\n--- Voice Control AC ---");
        alexa.powerOn();
        alexa.maxPower(); // Sets cooling to 100%
        alexa.powerOff();

        // 3. Control TV with Voice Controller (Demonstrating flexibility)
        VoiceController googleHome = new VoiceController(tv);
        System.out.println("\n--- Voice Control TV ---");
        googleHome.maxPower(); // Sets volume to 100%
    }
}
