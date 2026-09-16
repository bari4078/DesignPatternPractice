abstract class HospitalVisit{
    static int visitId = 0;
    public final void simulateVisit(String patientName){
        checkIn(patientName);
        recordVitals();
        assessment();
        treatment();
        dischargeSummary(patientName);
    }

    private void checkIn(String name){
        System.out.println("Check In, Patient Name: "+name+" Id:"+(++visitId));
    }

    private void recordVitals(){
        System.out.println("Temperature 98F, blood pressure 120/85");
    }
    private void dischargeSummary(String name){
        System.out.println("Discharging--------");
        System.out.println("Discharged patient: "+name);
        System.out.println("Situation: normal");
    }

    protected abstract void assessment();
    protected abstract void treatment();
}

class General extends HospitalVisit{

    @Override
    protected void assessment() {
        System.out.println("“Doctor performs normal diagnosis”");
    }

    @Override
    protected void treatment() {
        System.out.println("“Prescribe standard medicine”");
    }
    
}

class Pediatrics extends HospitalVisit{

    @Override
    protected void assessment() {
        System.out.println("“Doctor checks symptoms by ensuring child comfort level”");
    }

    @Override
    protected void treatment() {
        System.out.println("“Give child-safe medicine, friendly reassurance message”");
    }
    
}

class Emergency extends HospitalVisit{

    @Override
    protected void assessment() {
        System.out.println("“Quick triage check (urgent/non-urgent)”");
    }

    @Override
    protected void treatment() {
        System.out.println("“Immediate emergency procedure”");
    }
    
}

class Main{
    public static void main(String[] args) {
        Emergency emergency = new Emergency();
        General general = new General();
        Pediatrics pediatrics = new Pediatrics();

        emergency.simulateVisit("Alex");
        general.simulateVisit("Emma");
        pediatrics.simulateVisit("Peter");
    }
}