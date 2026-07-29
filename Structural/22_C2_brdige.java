interface TransportMethod{
    void dispatch();
}

class DroneDelivery implements TransportMethod{
    @Override
    public void dispatch(){
        System.out.println("Dispatching via Drone with safety check");
    }
}

class BikeCourier implements TransportMethod{
    @Override
    public void dispatch(){
        System.out.println("Dispatching via Drone with safety check");
    }
}

abstract class DeliveryType{
    protected TransportMethod transportMethod;

    public DeliveryType(TransportMethod m){
        transportMethod = m;
    }
    public abstract void processDelivery();
}

class StandardDelivery extends DeliveryType{
    public StandardDelivery(TransportMethod m){
        super(m);
    }
    @Override
    public void processDelivery(){
        System.out.println("Calculating Standard Pricing. Estimated time: 24hrs");
        transportMethod.dispatch();
    }
}

class ExpressDelivery extends DeliveryType{
    public ExpressDelivery(TransportMethod tm){
        super(tm);
    }
    @Override
    public void processDelivery(){
        System.out.println("Calculating Express Pricing. Estimated time: 4hrs");
    }
}
