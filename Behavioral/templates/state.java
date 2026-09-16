// 1. The Abstraction
interface State {
    void handleRequest(StateContext context);
}

// 2. The Context (Passed into the states so they can change it)
class StateContext {
    private State currentState;

    public void setState(State state) {
        this.currentState = state;
    }

    public void request() {
        currentState.handleRequest(this);
    }
}

// 3. The Concrete States (They trigger the transition)
class StartState implements State {
    public void handleRequest(StateContext context) {
        System.out.println("In Start State. Transitioning to End State...");
        context.setState(new EndState()); // State changes itself!
    }
}

class EndState implements State {
    public void handleRequest(StateContext context) {
        System.out.println("In End State. Process finished.");
    }
}

// 4. Main Demo
class Main {
    public static void main(String[] args) {
        StateContext context = new StateContext();
        context.setState(new StartState());
        
        context.request(); // Triggers StartState, moves to EndState
        context.request(); // Triggers EndState
    }
}