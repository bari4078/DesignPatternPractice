import java.util.*;

class Alert{
    String title;
    String category;
    String location;
    String severityLevel;
    String safetyInstructions;
    public Alert(String title, String category, String location, String severityLevel, String safetyInstructions) {
        this.title = title;
        this.category = category;
        this.location = location;
        this.severityLevel = severityLevel;
        this.safetyInstructions = safetyInstructions;
    }
    public String getTitle() {
        return title;
    }
    @Override
    public String toString() {
        return "Alert [title=" + title + ", category=" + category + ", location=" + location + ", severityLevel="
                + severityLevel + ", safetyInstructions=" + safetyInstructions + "]";
    }
    public String getCategory() {
        return category;
    }
    public String getLocation() {
        return location;
    }
    public String getSeverityLevel() {
        return severityLevel;
    }
    public String getSafetyInstructions() {
        return safetyInstructions;
    }
    
}

interface CitizenObserver{
    public void update(Alert alert);
}

interface AlertPublisher{
    public void subscribe(CitizenObserver o, String category);
    public void unsubscribe(CitizenObserver o, String category);
    public void updateObservers(Alert alert);
}

class Citizen implements CitizenObserver{
    String name;
    List<Alert> receivedAlerts;
    public Citizen(String name) {
        this.name = name;
        this.receivedAlerts = new ArrayList<>();
    }

    public void update(Alert alert){
        receivedAlerts.add(alert);
        System.out.println("Alert for: "+name+", Received Alert: "+alert.getTitle());
    }

    public void displayReceivedAlerts(){
        System.out.println(name+"'s alert history:");
        for (Alert alert : receivedAlerts) {
            System.out.println(alert.getTitle());
        }
    }
}

class BDAlertSystem implements AlertPublisher{

    private Map<String, List<CitizenObserver>> subscribers;  
    public BDAlertSystem() {
        subscribers = new HashMap<>();
    }
    @Override
    public void subscribe(CitizenObserver o, String category) {
        if(!subscribers.containsKey(category)){
            subscribers.put(category, new ArrayList<>());
        }
        List<CitizenObserver> tempList = subscribers.get(category);
        if(tempList != null && !tempList.contains(o)) tempList.add(o);
        
    }
    @Override
    public void unsubscribe(CitizenObserver o, String category) {
        List<CitizenObserver> tempList = subscribers.get(category);
        if(tempList != null) tempList.remove(o);
        
    }
    @Override
    public void updateObservers(Alert alert) {
        var category = alert.getCategory();
        var tempList = subscribers.get(category);

        if(tempList != null){
            for (CitizenObserver citizenObserver : tempList) {
                citizenObserver.update(alert);
            }
        }
    }

    
}


class Main{
    public static void main(String[] args) {
        Citizen abid = new Citizen("Abid");
        Citizen sarah = new Citizen("Sarah");
        Citizen frank = new Citizen("Frank");

        AlertPublisher bdGovt = new BDAlertSystem();

        bdGovt.subscribe(frank, "Earthquake");
        bdGovt.subscribe(frank, "Fire");
        bdGovt.subscribe(frank, "Flood");

        bdGovt.subscribe(sarah, "Earthquake");
        bdGovt.subscribe(sarah, "Fire");

        bdGovt.subscribe(abid, "Earthquake");
        bdGovt.subscribe(abid, "Earthquake");


        Alert dhakaEarthquake = new Alert("Huge Earthquake",
                                        "Earthquake",
                                        "Dhaka",
                                        "High",
                                        "Stay safe");
        Alert uttaraFire = new Alert("Fire at Milestone College",
                                        "Fire",
                                        "Uttara, Dhaka",
                                        "High",
                                        "Seek help");

        Alert farmgateFlood = new Alert("Science College flooded",
                                        "Flood",
                                        "Farmgate, Dhaka",
                                        "Low",
                                        "Stay home");

        bdGovt.updateObservers(farmgateFlood);
        bdGovt.updateObservers(uttaraFire);
        bdGovt.updateObservers(dhakaEarthquake);

        bdGovt.unsubscribe(frank, "Earthquake");
        bdGovt.unsubscribe(sarah, "Fire");
        bdGovt.unsubscribe(frank, "Earthquake");

        bdGovt.updateObservers(farmgateFlood);
        bdGovt.updateObservers(uttaraFire);
        bdGovt.updateObservers(dhakaEarthquake);
        
        abid.displayReceivedAlerts();
        sarah.displayReceivedAlerts();
        frank.displayReceivedAlerts();

    }
}