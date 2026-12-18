import java.util.LinkedList;
import java.util.Scanner;

class BusRoute {
    private LinkedList<String> stops = new LinkedList<>();

    void addAtBeginning(String stop) {
        stops.addFirst(stop);
        System.out.println("Added '" + stop + "' at the beginning.");
    }

    void addAtEnd(String stop) {
        stops.addLast(stop);
        System.out.println("Added '" + stop + "' at the end.");
    }

    void addAtPosition(int pos, String stop) {
        if (pos < 0 || pos > stops.size()) {
            System.out.println("Invalid position.");
            return;
        }
        stops.add(pos, stop);
        System.out.println("Added '" + stop + "' at position " + pos + ".");
    }

    void removeByName(String stop) {
        if (stops.remove(stop)) System.out.println("Removed '" + stop + "'.");
        else System.out.println("Bus stop '" + stop + "' not found.");
    }

    void removeByPosition(int pos) {
        if (pos < 0 || pos >= stops.size()) {
            System.out.println("Invalid position. Bus stop not found.");
            return;
        }
        System.out.println("Removed '" + stops.remove(pos) + "'.");
    }

    void search(String stop) {
        int idx = stops.indexOf(stop);
        if (idx >= 0) System.out.println("'" + stop + "' found at position " + idx + ".");
        else System.out.println("Bus stop '" + stop + "' not found.");
    }

    void display() {
        if (stops.isEmpty()) {
            System.out.println("Route is empty.");
            return;
        }
        System.out.println("Route: " + String.join(" -> ", stops));
    }
}

public class Program12a {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BusRoute route = new BusRoute();
        int choice;
        do {
            System.out.println("\n1.Add at beginning 2.Add at end 3.Add at position 4.Remove by name");
            System.out.println("5.Remove by position 6.Search 7.Display 8.Exit");
            System.out.print("Choice: ");
            choice = Integer.parseInt(sc.nextLine().trim());
            switch (choice) {
                case 1:
                    System.out.print("Stop name: ");
                    route.addAtBeginning(sc.nextLine());
                    break;
                case 2:
                    System.out.print("Stop name: ");
                    route.addAtEnd(sc.nextLine());
                    break;
                case 3:
                    System.out.print("Position: ");
                    int p = Integer.parseInt(sc.nextLine().trim());
                    System.out.print("Stop name: ");
                    route.addAtPosition(p, sc.nextLine());
                    break;
                case 4:
                    System.out.print("Stop name: ");
                    route.removeByName(sc.nextLine());
                    break;
                case 5:
                    System.out.print("Position: ");
                    route.removeByPosition(Integer.parseInt(sc.nextLine().trim()));
                    break;
                case 6:
                    System.out.print("Stop name: ");
                    route.search(sc.nextLine());
                    break;
                case 7:
                    route.display();
                    break;
                case 8:
                    System.out.println("Exiting.");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 8);
    }
}
