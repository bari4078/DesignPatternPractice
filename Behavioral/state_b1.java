import java.lang.ref.ReferenceQueue;

interface ReturnState{
    public default void updateReason(ReturnRequest context,String s){
        System.out.println("Error: Cannot update reason in current state");
    }

    public default void approve(ReturnRequest context){
        System.out.println("Error: Cannot approve in current state");
    }

    public default void reject(ReturnRequest context){
        System.out.println("Error: Cannot reject in current state");
    }
    public default void cancel(ReturnRequest context){
        System.out.println("Error: Cannot cancel in current state");
    }
    public default void itemDelivered(ReturnRequest context){
        System.out.println("Error: Cannot mark item delivered in current state");
    }
    public default void inspect(ReturnRequest context,boolean eligible){
        System.out.println("Error: Cannot inspect in current state");
    }
    public default void refundSuccessful(ReturnRequest context){
        System.out.println("Error: Cannot verify refund success in current state");
    }
    public default void refundFailed(ReturnRequest context){
        System.out.println("Error: Cannot  in current state");
    }
}

class Requested implements ReturnState{

    @Override
    public void approve(ReturnRequest context) {
        System.out.println("Request Approved, setting state to approved");
        context.setCurrentState(new Approved());
    }

    @Override
    public void cancel(ReturnRequest context) {
        System.out.println("Request cancelled, setting state to cancelled");
        context.setCurrentState(new Cancelled());
    }

    @Override
    public void reject(ReturnRequest context) {
        System.out.println("Request rejected, setting state to rejected");
        context.setCurrentState(new Rejected());
    }

    @Override
    public void updateReason(ReturnRequest context, String s) {
        context.setReason(s);
        System.out.println("Updated reason to: "+s);
    }
    
}

class Approved implements ReturnState{

    @Override
    public void cancel(ReturnRequest context) {
        System.out.println("Request Cancelled");
        context.setCurrentState(new Cancelled());
    }

    @Override
    public void itemDelivered(ReturnRequest context) {
        System.out.println("Delivered");
        context.setCurrentState(new Delivered());
    }

}
class Delivered implements ReturnState{

    @Override
    public void inspect(ReturnRequest context, boolean eligible) {
        if(eligible){
            System.out.println("Inspecting Item");
            context.setCurrentState(new ProcessingRefund());
        } else{
            System.out.println("Not eligible for inspection");
            context.setCurrentState(new Rejected());
        }
        
    }

}

class ProcessingRefund implements ReturnState{

    @Override
    public void refundFailed(ReturnRequest context) {
        System.out.println("Refund failed");

    }

    @Override
    public void refundSuccessful(ReturnRequest context) {
        System.out.println("Refund successful");
        context.setCurrentState(new Refunded());
    }
    
}

class Refunded implements ReturnState{

}
class Rejected implements  ReturnState{

}

class Cancelled implements ReturnState{

}

class ReturnRequest{
    private ReturnState currentState;
    private String reason;

    public ReturnRequest(){
        this.currentState = new Requested();
    }

    public void setCurrentState(ReturnState currentState) {
        this.currentState = currentState;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public String getReason() {
        return reason;
    }

    public void updateReason(String reason){
        currentState.updateReason(this, reason);
    }
    public void approve(){
        currentState.approve(this);
    }
    public void reject(){
        currentState.reject(this);
    }
    public void cancel(){
        currentState.cancel(this);
    }
    public void itemDelivered(){
        currentState.itemDelivered(this);
    }
    public void inspect(boolean eligible){
        currentState.inspect(this, eligible);
    }
    public void refundSuccessful(){
        currentState.refundSuccessful(this);
    }
    public void refundFailed(){
        currentState.refundFailed(this);
    }
}

class Main{
    public static void main(String[] args) {
        System.out.println("Starting return request");
        ReturnRequest request = new ReturnRequest();

        request.updateReason("Item arrived damaged");
        request.inspect(true);
        request.approve();
        request.updateReason("Changed my mind");
        request.itemDelivered();
        request.refundFailed();
        request.cancel();
        request.refundSuccessful();
        request.approve();
    }
}