import java.util.Scanner;

class Passenger {
    String name;
    int ticketId;
    Passenger next;

    public Passenger(String name, int ticketId) {
        this.name = name;
        this.ticketId = ticketId;
        this.next = null;
    }
}

class TrainManager {
    private Passenger head;
    private int capacity;
    private int currentCount;

    public TrainManager(int capacity) {
        this.capacity = capacity;
        this.currentCount = 0;
        this.head = null;
    }

    public void addPassenger(String name, int id) {
        if (currentCount < capacity) {
            Passenger newPassenger = new Passenger(name, id);
            newPassenger.next = head;
            head = newPassenger;
            currentCount++;
            System.out.println("✅ Success");
        } else {
            System.out.println("⚠️ Full");
        }
    }

    public void displayPassengers() {
        Passenger temp = head;
        if (temp == null) {
            System.out.println("Empty");
            return;
        }
        while (temp != null) {
            System.out.println("ID: " + temp.ticketId + " | Name: " + temp.name);
            temp = temp.next;
        }
    }

    public void searchPassenger(int id) {
        Passenger temp = head;
        boolean found = false;
        while (temp != null) {
            if (temp.ticketId == id) {
                System.out.println("🔍 Found: " + temp.name);
                found = true;
                break;
            }
            temp = temp.next;
        }
        if (!found) System.out.println("❌ Not Found");
    }

    public void deletePassenger(int id) {
        Passenger curr = head, prev = null;
        while (curr != null && curr.ticketId != id) {
            prev = curr;
            curr = curr.next;
        }
        if (curr == null) {
            System.out.println("❌ Error");
            return;
        }
        if (prev == null) head = curr.next;
        else prev.next = curr.next;

        currentCount--;
        System.out.println("🗑️ Deleted");
    }
}

public class TrainSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Capacity: ");
        int cap = scanner.nextInt();
        TrainManager train = new TrainManager(cap);

        while (true) {
            System.out.println("\n1.Add 2.Display 3.Search 4.Delete 5.Exit");
            int choice = scanner.nextInt();

            if (choice == 1) {
                System.out.print("Name: "); String name = scanner.next();
                System.out.print("ID: "); int id = scanner.nextInt();
                train.addPassenger(name, id);
            } else if (choice == 2) {
                train.displayPassengers();
            } else if (choice == 3) {
                int sid = scanner.nextInt();
                train.searchPassenger(sid);
            } else if (choice == 4) {
                int did = scanner.nextInt();
                train.deletePassenger(did);
            } else if (choice == 5) {
                break;
            }
        }
    }
}
