enum Mood{
    calm, exhausted, happy
}

interface State{
    public void travelCheck(BrainSubscription context, float f);
    public void activateLux(BrainSubscription context, float hours);
    public void setMood(BrainSubscription context, Mood m);
    public void promote(BrainSubscription context);
    public void demote(BrainSubscription context);
}

class CommonState implements State{

    @Override
    public void activateLux(BrainSubscription context, float hours) {
        System.out.println("Activating lux for "+hours+" hours"); 
        context.setState(new LuxState());       
    }

    @Override
    public void demote(BrainSubscription context) {
        System.out.println("In common state, cant demote");
        
    }

    @Override
    public void promote(BrainSubscription context) {
        context.setState(new PlusState());
        
    }

    @Override
    public void setMood(BrainSubscription context, Mood m) {
        System.out.println("Mood Not Availabel");
        
    }

    @Override
    public void travelCheck(BrainSubscription context, float f) {
        if(f >= 0 && f <= 10){
            System.out.println("Stable");
        }
        else{
            System.out.println("Unstable, Alert! Bring into coverage");

        }
        
    }

}

class PlusState implements State{

    @Override
    public void activateLux(BrainSubscription context, float hours) {
        System.out.println("Activating lux for "+hours+" hours"); 
        context.setState(new LuxState());       
    }

    @Override
    public void demote(BrainSubscription context) {
        System.out.println("Demoting to common state");
        context.setState(new CommonState());
        
    }

    @Override
    public void promote(BrainSubscription context) {
        context.setState(new LuxState());
        
    }

    @Override
    public void setMood(BrainSubscription context, Mood m) {
        System.out.println("Mood Not Available");
        
    }

    @Override
    public void travelCheck(BrainSubscription context, float f) {
        if(f >= 0 && f <= 50){
            System.out.println("Stable");
        }
        else{
            System.out.println("Unstable, Alert! Bring into coverage");

        }
        
    }
    
}

class LuxState implements State{

    @Override
    public void activateLux(BrainSubscription context, float hours) {
        System.out.println("Already in lux"); 
    }

    @Override
    public void demote(BrainSubscription context) {
        System.out.println("Demoting to common state");
        context.setState(new PlusState());
        
    }

    @Override
    public void promote(BrainSubscription context) {
        
        System.out.println("Already in lux"); 
    }

    @Override
    public void setMood(BrainSubscription context, Mood m) {
        System.out.println("Setting mood to "+m);
        context.setMood(m);
    }

    @Override
    public void travelCheck(BrainSubscription context, float f) {
        if(f >= 0 && f <= 50){
            System.out.println("Stable");
        }
        else{
            System.out.println("Unstable, Alert! Bring into coverage");

        }
        
    }
    
}

class BrainSubscription{
    State currentState;
    Mood mood;

    BrainSubscription(State s){
        currentState = s;
    }

    public void setState(State currentState) {
        this.currentState = currentState;
    }

    public void travelCheck(float f){
        currentState.travelCheck(this, f);
    }

    public void activateLux(float hours){
        currentState.activateLux(this, hours);
    }

    public void setMood(Mood m){
        currentState.setMood(this, m);
    }

    public void promote(){
        currentState.promote(this);
    }

    public void demote(){
        currentState.demote(this);
    }
}

class Main{
    public static void main(String[] args) {
        BrainSubscription sub = new BrainSubscription(new CommonState());
        sub.travelCheck(15f);

    }
}