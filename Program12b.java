import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Scanner;

class Student {
    String usn;
    String name;
    String branch;
    double cgpa;

    Student(String usn, String name, String branch, double cgpa) {
        this.usn = usn;
        this.name = name;
        this.branch = branch;
        this.cgpa = cgpa;
    }

    void display() {
        System.out.println("USN: " + usn + ", Name: " + name + ", Branch: " + branch + ", CGPA: " + cgpa);
    }
}

class PlacementRegistration {
    private ArrayList<Student> list = new ArrayList<>();
    private HashMap<String, Student> map = new HashMap<>();

    void register(Student s) {
        if (map.containsKey(s.usn)) {
            System.out.println("Student with USN " + s.usn + " is already registered.");
            return;
        }
        list.add(s);
        map.put(s.usn, s);
        System.out.println("Registered " + s.name + ".");
    }

    void search(String usn) {
        Student s = map.get(usn);
        if (s != null) s.display();
        else System.out.println("No record found for USN " + usn);
    }

    void remove(String usn) {
        Student s = map.remove(usn);
        if (s != null) {
            list.remove(s);
            System.out.println("Removed record of " + s.name + ".");
        } else {
            System.out.println("No record found for USN " + usn);
        }
    }

    void displayAll() {
        if (list.isEmpty()) {
            System.out.println("No registered students.");
            return;
        }
        Iterator<Student> it = list.iterator();
        while (it.hasNext()) it.next().display();
    }
}

public class Program12b {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PlacementRegistration pr = new PlacementRegistration();
        int choice;
        do {
            System.out.println("\n1.Register 2.Search by USN 3.Remove 4.Display all 5.Exit");
            System.out.print("Choice: ");
            choice = Integer.parseInt(sc.nextLine().trim());
            switch (choice) {
                case 1:
                    System.out.print("USN: ");
                    String usn = sc.nextLine();
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Branch: ");
                    String branch = sc.nextLine();
                    System.out.print("CGPA: ");
                    double cgpa = Double.parseDouble(sc.nextLine().trim());
                    pr.register(new Student(usn, name, branch, cgpa));
                    break;
                case 2:
                    System.out.print("USN: ");
                    pr.search(sc.nextLine());
                    break;
                case 3:
                    System.out.print("USN: ");
                    pr.remove(sc.nextLine());
                    break;
                case 4:
                    pr.displayAll();
                    break;
                case 5:
                    System.out.println("Exiting.");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 5);
    }
}
