import java.util.*;

enum Priority{
    LOW,
    MEDIUM,
    HIGH    
}

class Task{
    private String id;
    private int startTime;
    private int endTime;
    private Priority priority;
    public String getId() {
        return id;
    }
    public int getStartTime() {
        return startTime;
    }
    public int getEndTime() {
        return endTime;
    }
    public Priority getPriority() {
        return priority;
    }
    public int getExecutionTime(){
        return endTime - startTime;
    }
    @Override
    public String toString() {
        return "Task [id=" + id + ", startTime=" + startTime + ", endTime=" + endTime + ", execution time="+getExecutionTime()+" priority=" + priority + "]";
    } 
}

interface SchedulingStrategy{
    public Task selectNextTask(List<Task> tasks);
    public String getPolicyName();
}

class FCFSStrategy implements  SchedulingStrategy{
    @Override 
    public Task selectNextTask(List<Task> tasks){
        return tasks.stream().min(Comparator.comparingInt(Task::getStartTime)).orElse(null);

    }

     
    @Override
    public String getPolicyName() {
        return "FCFS";
    }
}

class PriorityStrategy implements  SchedulingStrategy{

    @Override
    public String getPolicyName() {
        return "Priority Scheduling";
    }

    @Override
    public Task selectNextTask(List<Task> tasks) {
        return tasks.stream().min(Comparator.comparing(Task::getPriority).thenComparing(Task::getStartTime)).orElse(null);

    }
    
}

class SJFStrategy implements SchedulingStrategy{

    @Override
    public String getPolicyName() {
        return "SJF";
    }

    @Override
    public Task selectNextTask(List<Task> tasks) {
        return tasks.stream()
                .min(Comparator.comparing(Task::getExecutionTime)
                .thenComparing(Task::getStartTime))
                .orElse(null);
    }
    
}

class TaskScheduler{
    private List<Task> waitingQueue;
    private SchedulingStrategy preferredPolicy;

    public TaskScheduler(List<Task> waitingQueue, SchedulingStrategy preferredPolicy) {
        this.waitingQueue = waitingQueue;
        this.preferredPolicy = preferredPolicy;
    }
    public void setPreferredPolicy(SchedulingStrategy preferredPolicy) {
        this.preferredPolicy = preferredPolicy;
    }

    public void addTask(Task t){
        waitingQueue.add(t);
    }
    
    private SchedulingStrategy determinePolicy(){
        boolean hasHighPriority = false;
        int shortTaskCount = 0;

        for(Task t: waitingQueue){
            if(t.getPriority() == Priority.HIGH){
                hasHighPriority = true;
            }
            if(t.getExecutionTime() <= 3){
                shortTaskCount++;
            }
        }

        if(hasHighPriority){
            return new PriorityStrategy();
        }
        else if(shortTaskCount >= 3){
            return new SJFStrategy();
        }
        else{
            return preferredPolicy;
        }
    }

    public void executeNextTask(){
        if(waitingQueue.isEmpty()){
            System.out.println("Waiting queue is empty");

        }

        SchedulingStrategy currentPolicy = determinePolicy();

        Task taskToExecute = currentPolicy.selectNextTask(waitingQueue);

        waitingQueue.remove(taskToExecute);
        System.out.println("Executed: "+taskToExecute.getId()+"| policy used: "+currentPolicy.getPolicyName());

    }

    public void executeAll(){
        while(!waitingQueue.isEmpty()){
            executeNextTask();
        }
    }
}