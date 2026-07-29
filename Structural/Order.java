import java.util.ArrayList; 
import java.util.List; 
 
interface OrderItem{
    public double getPrice();
    public void print(String s);
}

class Food implements OrderItem{
    double price;
    String name;
    public Food(String n,double p){
        price = p; name = n;
    }
    public double getPrice(){
        return price;
    }
    public void print(String s){
        System.out.println(s+"Food: "+name+"("+ price+")");
    }
}

class Grocery implements OrderItem{
    double price;
    String name;
    public Grocery(String n,double p){
        price = p; name = n;
    }
    public double getPrice(){
        return price;
    }
    public void print(String s){
        System.out.println(s+"Grocery: "+name+"("+ price+")");
    }
}

class SetMenu implements OrderItem{
    String name;
    ArrayList<Food> items = new ArrayList<>();

    public SetMenu(String n){
        name = n;
    }


    public void addFood(Food f){
        items.add(f);
    }

    public double getPrice(){
        double price = 0.0;
        for (Food food : items) {
            price += food.getPrice();
        }
        return price*0.9;
    }

    public void print(String s){
        System.out.println(s+"Set Menu: "+name);
        for (OrderItem orderItem : items) {
            orderItem.print(" ");
        }
    }
}

class GroceryPackage implements OrderItem{
    String name;
    ArrayList<OrderItem> items = new ArrayList<>();
    public GroceryPackage(String n){
        name = n;
    }
    public void add(OrderItem i){
        items.add(i);
    }

    public double getPrice(){
        double price = 0.0;
        for (OrderItem food : items) {
            price += food.getPrice();
        }
        return price;
    }

    public void print(String s){
        System.out.println(s+"Package: "+name);
        for (OrderItem orderItem : items) {
            orderItem.print(" ");
        }
    }
}

public class Order { 
 
    private List<OrderItem> items = new ArrayList<>(); 
 
    public void add(OrderItem item) { 
        items.add(item); 
    } 
 
    public double getTotalPrice() { 
 
        double total = 0; 
        
        for (OrderItem item : items) { 
            total += item.getPrice(); 
        } 
 
        return total; 
    } 
 
    public void printReceipt() { 
 
        System.out.println("========== RECEIPT =========="); 
 
        for (OrderItem item : items) { 
            item.print(""); 
        } 
 
        System.out.println("-----------------------------"); 
        System.out.printf("Total Bill: £%.2f%n", getTotalPrice()); 
    } 
} 

class Main { 
 
    public static void main(String[] args) { 
 
        // Foods 
        Food burger = new Food("Burger", 8); 
        Food pizza = new Food("Pizza", 10); 
        Food fries = new Food("French Fries", 3); 
 
        // Set Menu 
        SetMenu lunch = new SetMenu("Lunch Combo"); 
        lunch.addFood(burger); 
        lunch.addFood(fries); 
 
        // Grocery Items 
        Grocery rice = new Grocery("Rice", 20); 
        Grocery oil = new Grocery("Cooking Oil", 12); 
        Grocery eggs = new Grocery("Eggs", 6); 
        Grocery sugar = new Grocery("Sugar", 5); 
 
        // Small Package 
        GroceryPackage breakfastPack = new GroceryPackage("Breakfast Pack"); 
        breakfastPack.add(eggs); 
        breakfastPack.add(sugar); 
 
        // Large Package (contains another package) 
        GroceryPackage monthlyPack = new GroceryPackage("Monthly Essentials"); 
        monthlyPack.add(rice); 
        monthlyPack.add(oil); 
        monthlyPack.add(breakfastPack); 
 
        // Customer Order 
        Order order = new Order(); 
 
        order.add(pizza); 
        order.add(lunch); 
        order.add(rice); 
        order.add(monthlyPack); 
 
        order.printReceipt(); 
    } 
} 