interface Package{
    public void getContent();
    public double getPrice();
}

class StandardPackage implements Package{
    public void getContent(){
        System.out.println("[Standard Package]");
    }
    public double getPrice(){
        return 1000.0;
    }
}

class SpecialPackage implements Package{
    public void getContent(){
        System.out.println("[Special Package]");
    }
    public double getPrice(){
        return 1500.0;
    }
}

class PremiumPackage implements Package{
    public void getContent(){
        System.out.println("[Premium Package]");
    }
    public double getPrice(){
        return 2000.0;
    }
}

abstract class PackageDecorator implements Package{
    Package wrappedPackage;
    public PackageDecorator(Package p){
        wrappedPackage = p;
    }
    public void getContent(){
        wrappedPackage.getContent();
    }
    public double getPrice(){
        return wrappedPackage.getPrice();
    }
}

class AddFruits extends PackageDecorator{
    public AddFruits(Package package1){
        super(package1);
    }

    public void getContent(){
        super.getContent();
        System.out.println("+[Fruits added]");
    }
    public double getPrice(){
        return super.getPrice() + 600.0;
    }
}

class AddSweets extends PackageDecorator{
    public AddSweets(Package package1){
        super(package1);
    }

    public void getContent(){
        super.getContent();
        System.out.println("+[Sweets added]");
    }

    public double getPrice(){
        return super.getPrice() + 1000.0;
    }
}

class AddPremPackaging extends PackageDecorator{
    public AddPremPackaging(Package package1){
        super(package1);
    }

    public void getContent(){
        super.getContent();
        System.out.println("+[Premium Packaging added]");
    }
    public double getPrice(){
        return super.getPrice() + 90.0;
    }
}

class Main{
    public static void main(String[] args) {
        Package myNormalPackage = new StandardPackage();
        myNormalPackage.getContent();
        Package myMaxPackage = new PremiumPackage();
        myMaxPackage = new AddPremPackaging(myMaxPackage);
        myMaxPackage = new AddFruits(myMaxPackage);
        myMaxPackage = new AddSweets(myMaxPackage);

        myMaxPackage.getContent();
    }
}