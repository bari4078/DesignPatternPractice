import java.util.*;

// ==========================================
// 1. Cargo Ship Domain Model
// ==========================================
class CargoShip {
    private final String shipId;
    private final int containerCount;
    private int containersUnloaded;
    private final boolean fuelEmergency;
    private int assignedBerth = -1;
    private int assignedCranes = 0;

    public CargoShip(String shipId, int containerCount, boolean fuelEmergency) {
        this.shipId = shipId;
        this.containerCount = containerCount;
        this.fuelEmergency = fuelEmergency;
        this.containersUnloaded = 0;
    }

    public String getShipId() {
        return shipId;
    }

    public int getContainerCount() {
        return containerCount;
    }

    public boolean hasFuelEmergency() {
        return fuelEmergency;
    }

    public void setUnloadedContainers(int count) {
        this.containersUnloaded = Math.min(count, containerCount);
    }

    public double getOffloadPercentage() {
        return ((double) containersUnloaded / containerCount) * 100.0;
    }

    public int getRequiredCranes() {
        return containerCount <= 1000 ? 1 : 2;
    }

    public int getAssignedBerth() {
        return assignedBerth;
    }

    public void setAssignedBerth(int assignedBerth) {
        this.assignedBerth = assignedBerth;
    }

    public int getAssignedCranes() {
        return assignedCranes;
    }

    public void setAssignedCranes(int assignedCranes) {
        this.assignedCranes = assignedCranes;
    }

    @Override
    public String toString() {
        return String.format("[%s | Containers: %d | Emergency: %b | Offloaded: %.1f%%]",
                shipId, containerCount, fuelEmergency, getOffloadPercentage());
    }
}

// ==========================================
// 2. Mediator Interface
// ==========================================
interface PortMediator {
    void registerUnit(PortUnit unit);
    void requestEntry(CargoShip ship);
    void notify(PortUnit sender, String event, Object data);
    void releaseResources(CargoShip ship);
}

// ==========================================
// 3. Colleague Base Class
// ==========================================
abstract class PortUnit {
    protected final String name;
    protected PortMediator mediator;

    public PortUnit(String name, PortMediator mediator) {
        this.name = name;
        this.mediator = mediator;
    }

    public String getName() {
        return name;
    }

    public void setMediator(PortMediator mediator) {
        this.mediator = mediator;
    }
}

// ==========================================
// 4. Concrete Colleagues
// ==========================================

// Berth Allocation Unit (Manages Berths 1 to 3 for this simulation)
class BerthAllocationUnit extends PortUnit {
    private final int totalBerths;
    private final Map<Integer, CargoShip> berthOccupancy = new LinkedHashMap<>();

    public BerthAllocationUnit(int totalBerths, PortMediator mediator) {
        super("BerthAllocationUnit", mediator);
        this.totalBerths = totalBerths;
        for (int i = 1; i <= totalBerths; i++) {
            berthOccupancy.put(i, null);
        }
    }

    public int allocateBerth(CargoShip ship) {
        for (Map.Entry<Integer, CargoShip> entry : berthOccupancy.entrySet()) {
            if (entry.getValue() == null) {
                entry.setValue(ship);
                ship.setAssignedBerth(entry.getKey());
                return entry.getKey();
            }
        }
        return -1;
    }

    public void releaseBerth(int berthId) {
        if (berthOccupancy.containsKey(berthId)) {
            berthOccupancy.put(berthId, null);
        }
    }

    public boolean hasAvailableBerth() {
        return berthOccupancy.containsValue(null);
    }

    public Map<Integer, CargoShip> getActiveBerths() {
        return berthOccupancy;
    }
}

// Tugboat Fleet (Requires 2 tugboats per docking/undocking maneuver)
class TugboatFleet extends PortUnit {
    private int availableTugboats;

    public TugboatFleet(int totalTugboats, PortMediator mediator) {
        super("TugboatFleet", mediator);
        this.availableTugboats = totalTugboats;
    }

    public boolean reserveTugboats(int count) {
        if (availableTugboats >= count) {
            availableTugboats -= count;
            return true;
        }
        return false;
    }

    public void releaseTugboats(int count) {
        availableTugboats += count;
    }

    public int getAvailableTugboats() {
        return availableTugboats;
    }
}

// Quay Crane Dispatcher
class QuayCraneDispatcher extends PortUnit {
    private int availableCranes;

    public QuayCraneDispatcher(int totalCranes, PortMediator mediator) {
        super("QuayCraneDispatcher", mediator);
        this.availableCranes = totalCranes;
    }

    public boolean allocateCranes(int count) {
        if (availableCranes >= count) {
            availableCranes -= count;
            return true;
        }
        return false;
    }

    public void releaseCranes(int count) {
        availableCranes += count;
    }

    public int getAvailableCranes() {
        return availableCranes;
    }
}

// ==========================================
// 5. Concrete Port Mediator
// ==========================================
class PortOperationMediator implements PortMediator {
    private BerthAllocationUnit berthUnit;
    private TugboatFleet tugboatFleet;
    private QuayCraneDispatcher craneDispatcher;

    // FIFO queue for normal ships, emergency ships bypass or preempt
    private final LinkedList<CargoShip> waitingQueue = new LinkedList<>();

    @Override
    public void registerUnit(PortUnit unit) {
        if (unit instanceof BerthAllocationUnit) {
            this.berthUnit = (BerthAllocationUnit) unit;
        } else if (unit instanceof TugboatFleet) {
            this.tugboatFleet = (TugboatFleet) unit;
        } else if (unit instanceof QuayCraneDispatcher) {
            this.craneDispatcher = (QuayCraneDispatcher) unit;
        }
    }

    @Override
    public void notify(PortUnit sender, String event, Object data) {
        System.out.println("[Event: " + event + "] triggered by " + sender.getName());
    }

    @Override
    public void requestEntry(CargoShip ship) {
        System.out.println("\n>>> Incoming Clearance Request: " + ship);

        // Check if resources are immediately available
        int neededCranes = ship.getRequiredCranes();
        boolean resourcesAvailable = berthUnit.hasAvailableBerth()
                && (tugboatFleet.getAvailableTugboats() >= 2)
                && (craneDispatcher.getAvailableCranes() >= neededCranes);

        if (resourcesAvailable) {
            grantDocking(ship);
            return;
        }

        // Handling Resource Contention & Emergency Preemption
        if (ship.hasFuelEmergency()) {
            System.out.println("[ALERT] Emergency vessel detected! Evaluating preemption options...");
            boolean preemptionSuccess = attemptPreemption(ship);
            if (!preemptionSuccess) {
                System.out.println("[ALERT] Cannot force undock any vessel yet. Emergency ship added to front of queue.");
                waitingQueue.addFirst(ship);
            }
        } else {
            System.out.println("[INFO] Resources unavailable. Ship " + ship.getShipId() + " placed into waiting queue.");
            waitingQueue.addLast(ship);
        }
    }

    private void grantDocking(CargoShip ship) {
        int berthId = berthUnit.allocateBerth(ship);
        tugboatFleet.reserveTugboats(2);
        craneDispatcher.allocateCranes(ship.getRequiredCranes());
        ship.setAssignedCranes(ship.getRequiredCranes());

        System.out.printf("[CLEARANCE GRANTED] %s escorted by 2 Tugboats into Berth %d. Assigned %d Crane(s).%n",
                ship.getShipId(), berthId, ship.getAssignedCranes());

        // Tugboats complete transit escort and are freed for other operations
        tugboatFleet.releaseTugboats(2);
    }

    private boolean attemptPreemption(CargoShip emergencyShip) {
        for (Map.Entry<Integer, CargoShip> entry : berthUnit.getActiveBerths().entrySet()) {
            CargoShip dockedShip = entry.getValue();

            // Emergency Preemption Rule: Berth occupant >= 80% completed
            if (dockedShip != null && dockedShip.getOffloadPercentage() >= 80.0) {
                System.out.printf("[PREEMPTION] Vessel %s is at %.1f%% offloading. Forcing early undocking to yield Berth %d.%n",
                        dockedShip.getShipId(), dockedShip.getOffloadPercentage(), entry.getKey());

                // Undock the preempted ship
                craneDispatcher.releaseCranes(dockedShip.getAssignedCranes());
                berthUnit.releaseBerth(entry.getKey());
                dockedShip.setAssignedBerth(-1);

                // Dock the emergency vessel immediately
                grantDocking(emergencyShip);
                return true;
            }
        }
        return false;
    }

    @Override
    public void releaseResources(CargoShip ship) {
        if (ship.getAssignedBerth() == -1) return;

        System.out.printf("\n<<< Offloading Complete: %s departing Berth %d. Releasing %d Cranes.%n",
                ship.getShipId(), ship.getAssignedBerth(), ship.getAssignedCranes());

        craneDispatcher.releaseCranes(ship.getAssignedCranes());
        berthUnit.releaseBerth(ship.getAssignedBerth());
        ship.setAssignedBerth(-1);
        ship.setAssignedCranes(0);

        // Process next vessel in the waiting queue
        processQueue();
    }

    private void processQueue() {
        if (waitingQueue.isEmpty()) return;

        CargoShip nextShip = waitingQueue.peek();
        int neededCranes = nextShip.getRequiredCranes();

        if (berthUnit.hasAvailableBerth()
                && (tugboatFleet.getAvailableTugboats() >= 2)
                && (craneDispatcher.getAvailableCranes() >= neededCranes)) {
            waitingQueue.poll();
            System.out.println("[QUEUE] Dispatching queued vessel " + nextShip.getShipId());
            grantDocking(nextShip);
        }
    }
}

// ==========================================
// 6. Test Driver
// ==========================================
public class Main {
    public static void main(String[] args) {
        PortOperationMediator portMediator = new PortOperationMediator();

        // Initialize terminal with 2 berths, 4 tugboats, and 3 cranes
        BerthAllocationUnit berthUnit = new BerthAllocationUnit(2, portMediator);
        TugboatFleet tugboats = new TugboatFleet(4, portMediator);
        QuayCraneDispatcher cranes = new QuayCraneDispatcher(3, portMediator);

        portMediator.registerUnit(berthUnit);
        portMediator.registerUnit(tugboats);
        portMediator.registerUnit(cranes);

        // Vessel 1: 800 containers (needs 1 crane)
        CargoShip shipA = new CargoShip("SHIP-Alpha", 800, false);
        // Vessel 2: 1200 containers (needs 2 cranes)
        CargoShip shipB = new CargoShip("SHIP-Bravo", 1200, false);
        // Vessel 3: 500 containers (normal, needs 1 crane)
        CargoShip shipC = new CargoShip("SHIP-Charlie", 500, false);
        // Vessel 4: Emergency fuel vessel
        CargoShip emergencyShip = new CargoShip("SHIP-Mayday", 600, true);

        // Step 1: Ship A and Ship B arrive and occupy all 2 berths and all 3 cranes
        portMediator.requestEntry(shipA);
        portMediator.requestEntry(shipB);

        // Step 2: Ship C arrives, resources are full -> Queued
        portMediator.requestEntry(shipC);

        // Step 3: Ship A offloads 85% of cargo (eligible for preemption)
        shipA.setUnloadedContainers(680); // 680 / 800 = 85.0%

        // Step 4: Emergency Vessel arrives -> Triggers preemption on Ship A
        portMediator.requestEntry(emergencyShip);

        // Step 5: Ship B finishes completely -> Clears Berth and pulls Ship C from queue
        portMediator.releaseResources(shipB);
    }
}