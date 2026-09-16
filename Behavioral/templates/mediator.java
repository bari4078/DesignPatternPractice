// 1. The Abstraction
interface Mediator {
    void notify(String sender, String event);
}

// 2. The Components (They only know about the Mediator)
class ComponentA {
    private Mediator mediator;
    public ComponentA(Mediator mediator) { this.mediator = mediator; }
    
    public void doWork() {
        System.out.println("Component A did work.");
        mediator.notify("A", "WorkDone");
    }
}

class ComponentB {
    public void react() {
        System.out.println("Component B is reacting to A's work.");
    }
}

// 3. The Central Hub (Contains the routing logic)
class ConcreteMediator implements Mediator {
    ComponentA compA;
    ComponentB compB;

    // Mediator holds references to all components
    public void setComponents(ComponentA a, ComponentB b) {
        this.compA = a;
        this.compB = b;
    }

    public void notify(String sender, String event) {
        if (sender.equals("A") && event.equals("WorkDone")) {
            System.out.println("Mediator routing message to B...");
            compB.react();
        }
    }
}

// 4. Main Demo
class Main {
    public static void main(String[] args) {
        ConcreteMediator mediator = new ConcreteMediator();
        
        ComponentA a = new ComponentA(mediator);
        ComponentB b = new ComponentB();
        
        mediator.setComponents(a, b);
        a.doWork(); // A talks to Mediator, Mediator talks to B
    }
}