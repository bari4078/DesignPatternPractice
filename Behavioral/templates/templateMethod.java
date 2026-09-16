// 1. The Skeleton (Abstract Class)
abstract class DataProcessingTemplate {
    
    // The Template Method: Marked 'final' so subclasses CANNOT change the order!
    public final void process() {
        readData();
        analyzeData();
        printReport(); // Default step
    }

    // 2. The Blanks (Subclasses MUST implement these)
    protected abstract void readData();
    protected abstract void analyzeData();

    // 3. The Hook (A default step that subclasses CAN override if they want, but don't have to)
    protected void printReport() {
        System.out.println("Printing standard report...\n");
    }
}

// 4. Concrete Implementation A
class CsvProcessor extends DataProcessingTemplate {
    @Override
    protected void readData() {
        System.out.println("Reading data from a CSV file...");
    }

    @Override
    protected void analyzeData() {
        System.out.println("Analyzing CSV data...");
    }
}

// 5. Concrete Implementation B
class DatabaseProcessor extends DataProcessingTemplate {
    @Override
    protected void readData() {
        System.out.println("Connecting to Database to read data...");
    }

    @Override
    protected void analyzeData() {
        System.out.println("Analyzing Database records...");
    }
    
    // Overriding the hook/default method
    @Override
    protected void printReport() {
        System.out.println("Printing highly secure Database report...\n");
    }
}

// 6. Main Demo
class Main {
    public static void main(String[] args) {
        DataProcessingTemplate csvTask = new CsvProcessor();
        csvTask.process(); // Automatically runs read -> analyze -> print
        
        DataProcessingTemplate dbTask = new DatabaseProcessor();
        dbTask.process();  // Automatically runs read -> analyze -> print
    }
}