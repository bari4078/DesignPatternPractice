import java.util.*;

interface Mediator{
    void notify(Collegue sender, String event, String studentId);
}

abstract class Collegue{
    protected Mediator mediator;
    public Collegue(Mediator m){
        mediator = m;
    }
}

class DeptOffice extends Collegue{
    public DeptOffice(Mediator m){
        super(m);
    }

    public void sendConfirmation(String studentId){
        System.out.println("Submitting confirmation for studentId: "+studentId);
        mediator.notify(this,"DEPT_CONFIRMED",studentId);
    }
}

class ExamController extends Collegue{
    public ExamController(Mediator m){
        super(m);
    }

    public void issueOfficeOrder(String studentId){
        System.out.println("Controller of Exams: Issuing Office Order for Student: "+studentId);
        mediator.notify(this,"ISSUE_OFFICE_ORDER",studentId);
    }

    public void issueCertificateAndTranscript(String studentId){
        System.out.println("Controller of Exams: Issuing Certificate and Transcript for Student: "+studentId);
        mediator.notify(this,"ISSUE_CERTIFICATE",studentId);
    }
}

class DSW extends Collegue{
    public DSW(Mediator m){
        super(m);
    }

    public void issueTestimonial(String studentId){
        System.out.println("DSW: Issuing Testimonial for Student: "+studentId);
        mediator.notify(this,"ISSUE_TESTIMONIAL",studentId);
    }
}

class Student extends Collegue{
    private String studentId;
    public Student(Mediator m, String studentId){
        super(m);
        this.studentId = studentId;
    }

    public String getStudentId(){
        return studentId;
    }

    public void receiveNotification(String msg){
        System.out.println("Student ["+studentId+"] Notification: "+msg);
    }
}

class BuetResultMediator implements Mediator{
    private DSW dsw;
    private ExamController examController;
    private DeptOffice deptOffice;
    private Map<String, Student> students = new HashMap<>();

    private static class StudentProgress{
        boolean deptConfirmed = false;
        boolean officeOrderIssued = false;
        boolean testimonialIssued = false;
        boolean certificateIssued = false;
    }

    private Map<String, StudentProgress> progressTracker = new HashMap<>(); 

    

    public void setDsw(DSW dsw) {
        this.dsw = dsw;
    }

    public void setExamController(ExamController examController) {
        this.examController = examController;
    }

    public void setDeptOffice(DeptOffice deptOffice) {
        this.deptOffice = deptOffice;
    }
    

    public void registerStudent(Student student){
        students.put(student.getStudentId(), student);
        progressTracker.put(student.getStudentId(), new StudentProgress());
    }
    
    @Override
    public void notify(Collegue sender, String event, String studentId){
        StudentProgress progress = progressTracker.get(studentId);
        Student student = students.get(studentId);
        if(progress == null){
            System.out.println("Error: Student Not Registered");
            return;
        }

        if(event.equalsIgnoreCase("DEPT_CONFIRMED")){
            progress.deptConfirmed = true;
            System.out.println("[Coordinator] Request Accepted, Department Confirmation Loggged for Student"+studentId);
            student.receiveNotification("Your Department Has Been Confirmed");
        }
        else if(event.equalsIgnoreCase("ISSUE_OFFICE_ORDER")){
            if(progress.deptConfirmed){
                progress.officeOrderIssued = true;
                System.out.println("[Coordinator] Request Accepted, Office Order Issued and Logged for Student"+studentId);
                student.receiveNotification("Your Office Order Has Been Issued");
            }
            else{
                System.out.println("[Coordinator] Request Rejected, Department Confirmation Required");
                student.receiveNotification("Department Confirmation Required");

            }
        }
        else if(event.equalsIgnoreCase("ISSUE_TESTIMONIAL")){
            if(progress.officeOrderIssued){
                progress.testimonialIssued = true;
                System.out.println("[Coordinator] Request Accepted, Testimonial Issued and Logged for Student"+studentId);
                student.receiveNotification("Your Testimonial Has Been Issued");
            }
            else{
                System.out.println("[Coordinator] Request Rejected, Office Order Needs to be Issued");
                student.receiveNotification("Office Order Needs to be Issued");
            }
        }
        else if(event.equalsIgnoreCase("ISSUE_CERTIFICATE")){
            if(progress.testimonialIssued){
                progress.certificateIssued = true;
                System.out.println("[Coordinator] Request Accepted, Certificate and Transcript Issued and Logged for Student"+studentId);
                student.receiveNotification("Your Certificate and Transcript Have Been Issued");
            }
            else{
                System.out.println("[Coordinator] Request Rejected, Testimonial Needs to be Issued");
                student.receiveNotification("Testimonial Needs to be Issued");
            }
        }

    }

    public void displayStatus(String studentId){
        StudentProgress progress = progressTracker.get(studentId);
        if(progress == null){
            System.out.println("Error: Student Not Registered");
            return;
        }
        System.out.println("Status for Student "+studentId+":");
        System.out.println("Department Confirmation: "+progress.deptConfirmed);
        System.out.println("Office Order Issued: "+(progress.officeOrderIssued));
        System.out.println("Testimonial Issued: "+(progress.testimonialIssued));
        System.out.println("Certificate and Transcript Issued: "+(progress.certificateIssued));
    }
}

class Main{
    public static void main(String[] args) {
        BuetResultMediator buet = new BuetResultMediator();

        DeptOffice cseDept = new DeptOffice(buet);
        DSW dsw = new DSW(buet);
        ExamController ec = new ExamController(buet);
        Student abid = new Student(buet, "2305000");

        buet.setDeptOffice(cseDept);
        buet.setDsw(dsw);
        buet.setExamController(ec);

        ec.issueOfficeOrder(abid.getStudentId());

        buet.registerStudent(abid);
        
        ec.issueOfficeOrder(abid.getStudentId());

        cseDept.sendConfirmation(abid.getStudentId());

        ec.issueCertificateAndTranscript(abid.getStudentId());

        ec.issueOfficeOrder(abid.getStudentId());

        dsw.issueTestimonial(abid.getStudentId());

        ec.issueCertificateAndTranscript(abid.getStudentId());

        buet.displayStatus(abid.getStudentId());
    }
}