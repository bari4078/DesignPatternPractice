interface InternalPaymentProcessor{
    public void process(double d);
}

class StandardProcessor implements InternalPaymentProcessor{
    public void process(double d){
        System.out.println("Standard Processor: Processed payment of $" + d);
    }
}

class StripeAdapter implements InternalPaymentProcessor{
    StripeAPI stripe;
    StripeAdapter(StripeAPI stripeAPI){
        stripe = stripeAPI;
    }
    public void process(double d){
        stripe.charge((int)(d*100), "USD");
    }
}

class LegacyBankAdapter implements InternalPaymentProcessor{
    LegacyBankXML legacyBank;
    public LegacyBankAdapter(LegacyBankXML lb){
        legacyBank = lb;
    }
    public void process(double d){
        String temp = "<transaction><amount>"+d+"</amount></transaction>";
        legacyBank.executeTransaction(temp);
    }
}

// DO NOT MODIFY EXISTING THIRD-PARTY CLASSES
class StripeAPI {
    public void charge(int amountInCents, String currency) {
        System.out.println("Stripe: Charged " + amountInCents + " cents in " + currency);
    }
}

class LegacyBankXML {
    public void executeTransaction(String xmlData) {
        System.out.println("LegacyBank processing XML:\n" + xmlData);
    }
}

// DO NOT MODIFY CHECKOUT SYSTEM
class CheckoutSystem {
    private InternalPaymentProcessor processor;

    public CheckoutSystem(InternalPaymentProcessor processor) {
        this.processor = processor;
    }

    public void checkout(double totalAmount) {
        processor.process(totalAmount);
    }
}

public class GeminiAdapter {
    public static void main(String[] args) {
        double cartTotal = 45.50; // $45.50

        // 1. Using Standard Internal Processor
        CheckoutSystem system1 = new CheckoutSystem(new StandardProcessor());
        System.out.println("--- Standard Checkout ---");
        system1.checkout(cartTotal);

        // 2. Using Stripe Adapter
        StripeAPI stripe = new StripeAPI();
        CheckoutSystem system2 = new CheckoutSystem(new StripeAdapter(stripe));
        System.out.println("\n--- Stripe Checkout ---");
        system2.checkout(cartTotal);

        // 3. Using Legacy Bank Adapter
        LegacyBankXML legacyBank = new LegacyBankXML();
        CheckoutSystem system3 = new CheckoutSystem(new LegacyBankAdapter(legacyBank));
        System.out.println("\n--- Legacy Bank Checkout ---");
        system3.checkout(cartTotal);
    }
}