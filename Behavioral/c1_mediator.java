import java.util.HashMap;
import java.util.Map;

interface Mediator{
    public void notify(Component sender, String event);
}

class PatientRecord{
    boolean pathologyReq = false;
    boolean radioReq = false;

    String pathologyRes = null;
    String radioRes = null;

    boolean isComplete(){
        boolean pathologyDone = !pathologyReq || pathologyRes != null;
        boolean radioDone = !radioReq || radioRes != null;

        return pathologyDone && radioDone;

    }
}
class EmergencyCenter implements  Mediator{
    private Doctor doctor;
    private Pathology pathology;
    private Radiology radio;

    private Map<String, PatientRecord> records = new HashMap<>();
    public void setDoctor(Doctor doctor) {
        this.doctor = doctor;
    }

    public void setPathology(Pathology pathology) {
        this.pathology = pathology;
    }

    public void setRadio(Radiology radio) {
        this.radio = radio;
    }

    

    @Override
    public void notify(Component sender, String event) { 

        var parts = event.split(":");
        String action = parts[0];
        String patientId = parts[1];

        if(action.equals("Request")){
            boolean needPatho = Boolean.parseBoolean(parts[2]);
            boolean needRadio = Boolean.parseBoolean(parts[3]);

            PatientRecord pr = new PatientRecord();

            pr.pathologyReq = needPatho;
            pr.radioReq = needRadio;
            records.put(patientId,pr);

            if(needPatho){
                System.out.println("Doctor: pathology requested for patient: "+patientId);
            }
            if(needRadio){
                System.out.println("Doctor: radiology requested for patient: "+patientId);

            }
        }
        else if(action.equals("Pathology")){
            String result = parts[2];
            PatientRecord record = records.get(patientId);
            record.pathologyRes = result;
            System.out.println("Pathology results received for patient: "+patientId);

            checkIfComplete(patientId, record);
        }
        else if(action.equals("Radiology")){
            String result = parts[2];
            PatientRecord record = records.get(patientId);
            record.pathologyRes = result;
            System.out.println("Radiology results received for patient: "+patientId);

            checkIfComplete(patientId, record);
        }
    }

    private void checkIfComplete(String patientId, PatientRecord record){
        if(record.isComplete()){
            System.out.println("EmergencyCenter: All tests complete for patient: "+patientId);
            doctor.receiveMessage("Complete results ready for patient: "+patientId);
            notifyPatient(patientId, "Your complete results are ready");
        }
    }

    private void notifyPatient(String patientId, String result){
        System.out.println("patient: "+patientId+" notified: "+result);

    }

}

abstract class Component{
    protected Mediator mediator;
    public Component(Mediator mediator){
        this.mediator = mediator;
    }
}

class Pathology extends  Component{
    public Pathology(Mediator m){
        super(m);
    }

    public void performTest(String patientId, String result){
        System.out.println("Performing pathology test for: "+patientId);
        mediator.notify(this,"Pathology:"+patientId+":"+result);
    }
}

class Radiology extends  Component{
    public Radiology(Mediator m){
        super(m);
    }

    public void performTest(String patientId, String result){
        System.out.println("Performing radiology test for: "+patientId);
        mediator.notify(this,"Radiology:"+patientId+":"+result);
    }
}

class Doctor extends Component{
    public Doctor(Mediator m){
        super(m);
    }

    public void assess(String patiendId, boolean doPathology, boolean doRadiology){
        System.out.println("Doctor examining patient: "+patiendId);
        mediator.notify(this, "Request:"+patiendId+":"+doPathology +":"+doRadiology);
    }

    public void receiveMessage(String msg){
        System.out.println("Doctor received: "+msg);
    }
}

class Main{
    public static void main(String[] args) {
        EmergencyCenter center = new EmergencyCenter();

        Doctor doctor = new Doctor(center);
        Pathology path = new Pathology(center);
        Radiology radio = new Radiology(center);

        center.setDoctor(doctor);
        center.setPathology(path);
        center.setRadio(radio);
        String patientId = "P101";
        doctor.assess(patientId, true, true);
        System.out.println();

        path.performTest(patientId, "CRITICAL");
        System.out.println();

        radio.performTest(patientId, "OK");
    }
}