import java.util.*;

interface GroupObserver{
    void update(String message);
}

interface BoardSubject{
    void subscribe(GroupObserver observer);
    void unsubscribe(GroupObserver observer);
    void notifyUsers(String message);
}

class RavenBoard implements  BoardSubject{
    ArrayList<GroupObserver> groups = new ArrayList<>();
    @Override
    public void notifyUsers(String message) {
        for(GroupObserver o:groups){
            o.update(message);
        }
    }

    @Override
    public void subscribe(GroupObserver observer) {
        groups.add(observer);
    }

    @Override
    public void unsubscribe(GroupObserver observer) {
        groups.remove(observer);
    }

    public void postMessage(String msg){
        System.out.println("New scroll posted: "+msg);
        notifyUsers(msg);
    }

}


class Scouts implements GroupObserver{

    @Override
    public void update(String message) {
        System.out.println("Scouts revieved message: "+message);
    }
    
}

class SupplyTeam implements GroupObserver{

    @Override
    public void update(String message) {
        System.out.println("Supply Team revieved message: "+message);
    }
    
}

class Commander implements GroupObserver{

    @Override
    public void update(String message) {
        System.out.println("Commander revieved message: "+message);
    }
    
}


class Main{
    public static void main(String[] args) {
        RavenBoard board = new RavenBoard();

        Commander commander = new Commander();
        SupplyTeam supplyTeam = new SupplyTeam();
        Scouts scouts = new Scouts();

        board.subscribe(scouts);
        board.subscribe(commander);
        board.subscribe(supplyTeam);

        board.postMessage("Wildlings spotted near the wall!");

        board.unsubscribe(scouts);

        board.postMessage("Fall back to castle");
    }
}