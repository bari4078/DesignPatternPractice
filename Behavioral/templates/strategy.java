// 1. The Abstraction
interface Strategy {
    void executeLogic();
}

// 2. The Concrete Implementations
class StrategyA implements Strategy {
    public void executeLogic() { System.out.println("Executing Strategy A"); }
}

class StrategyB implements Strategy {
    public void executeLogic() { System.out.println("Executing Strategy B"); }
}

// 3. The Context (Holder)
class Context {
    private Strategy strategy;

    public void setStrategy(Strategy strategy) {
        this.strategy = strategy;
    }

    public void run() {
        if (strategy != null) {
            strategy.executeLogic();
        }
    }
}

// 4. Main Demo
class Main {
    public static void main(String[] args) {
        Context context = new Context();
        
        context.setStrategy(new StrategyA());
        context.run(); // Output: Executing Strategy A
        
        context.setStrategy(new StrategyB());
        context.run(); // Output: Executing Strategy B
    }
}