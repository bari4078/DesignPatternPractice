import java.util.ArrayList;
import java.util.List;

interface DiscountStrategy{
    public double calculateDiscount(double price, String category, String method);
}


class PurchaseAmountDiscount implements  DiscountStrategy{

    @Override
    public double calculateDiscount(double price, String category, String method) {
        if(price >= 5000) return 0.25;
        else if(price >= 4000) return 0.2;
        else if(price >= 3000) return 0.15;
        return 0;
    }
     
}

class CustomerCategoryDiscount implements  DiscountStrategy{

    @Override
    public double calculateDiscount(double price, String category, String method) {
        if(category.equals("REGULAR")) return 0.05;
        else if(category.equals("PREMIUM")) return 0.15;
        return 0;
    }
     
}

class PaymentMethodDiscount implements  DiscountStrategy{

    @Override
    public double calculateDiscount(double price, String category, String method) {
        if(method.equals("CARD")) return 0.02;
        else if(method.equals("CASH")) return 0.08;
        else if(method.equals("MFS")) return 0.05;
        return 0;
    }
     
}

class DiscountSelection{
    private List<DiscountStrategy> strategies = new ArrayList<>();

    public void addStrategy(DiscountStrategy ds){
        strategies.add(ds);
    }


    public void showDiscount(double price,String category, String method){
        double max = 0.0;

        for(DiscountStrategy strategy: strategies){
            var curr = strategy.calculateDiscount(price, category, method);
            if(curr > max) max = curr;
        }

        System.out.println("Applied discount: "+100*max);
    }   
}

class Main{
    public static void main(String[] args) {
        System.out.println("Purchase Amount: 5500");
        System.out.println("Customer Type   : PREMIUM \nPayment Method  : CASH");

        DiscountSelection mydiscount = new DiscountSelection();

        mydiscount.addStrategy(new PaymentMethodDiscount());
        mydiscount.addStrategy(new CustomerCategoryDiscount());
        mydiscount.addStrategy(new PurchaseAmountDiscount());
        mydiscount.showDiscount(5500, "PREMIUM", "CASH");
    }


}