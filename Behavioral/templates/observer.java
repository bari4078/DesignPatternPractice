import java.util.ArrayList;
import java.util.List;

// 1. The Subscriber Abstraction
interface Observer {
    void update(String message);
}

// 2. The Concrete Subscribers
class ConcreteObserver implements Observer {
    private String name;
    public ConcreteObserver(String name) { this.name = name; }

    public void update(String message) {
        System.out.println(name + " received alert: " + message);
    }
}

// 3. The Publisher (Maintains the list and loops through it)
class Subject {
    private List<Observer> observers = new ArrayList<>();

    public void subscribe(Observer o) {
        observers.add(o);
    }

    public void changeState(String newStatus) {
        System.out.println("Subject changed state to: " + newStatus);
        
        // Notify everyone!
        for (Observer o : observers) {
            o.update(newStatus);
        }
    }
}

// 4. Main Demo
class Main {
    public static void main(String[] args) {
        Subject channel = new Subject();
        
        channel.subscribe(new ConcreteObserver("User1"));
        channel.subscribe(new ConcreteObserver("User2"));
        
        channel.changeState("New Video Uploaded!"); 
    }
}