import java.util.ArrayList;

interface GroceryComponent{
    double getPrice();
    double getWeight();
    void display(String indent);
}

class SingleItem implements GroceryComponent{
    private String name;
    private double weight;
    private double price;

    public SingleItem(String name, double weight, double price){
        this.name = name;
        this.weight = weight;
        this.price = price;
    }

    public double getWeight() {
        return weight;
    }

    public double getPrice() {
        return price;
    }

    public void display(String indent){
        System.out.println(indent+"- "+name+" Price: $"+ price+ " Wt:"+weight+"Kg");
    }
}

class Package implements GroceryComponent{
    ArrayList<GroceryComponent> components = new ArrayList<>();
    String name;

    public Package(String name){
        this.name = name;
    }

    public void addComponent(GroceryComponent component){
        components.add(component);
    }

    public double getPrice(){
        double total = 0.0;
        for(GroceryComponent component: components){
            total += component.getPrice();
        }
        return total;
    }

    public double getWeight(){
        double total = 0.0;
        for(GroceryComponent component: components){
            total += component.getWeight();
        }
        return total;
    }

    public void display(String indent){
        System.out.println(indent + "+ [Package] "+name);
        for(GroceryComponent component:components){
            component.display(indent+ " ");
        }

    }
}

