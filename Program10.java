import java.util.Scanner;

enum Result { PASS, FAIL, ABSENT }

class Student {
    String usn;
    String name;
    Integer marks;      // wrapper object (autoboxing)
    Result resultStatus;

    Student(String usn, String name, Integer marks) {
        this.usn = usn;
        this.name = name;
        this.marks = marks;           // autoboxing int -> Integer
        int m = this.marks;           // unboxing Integer -> int
        if (m == -1) resultStatus = Result.ABSENT;
        else if (m >= 40) resultStatus = Result.PASS;
        else resultStatus = Result.FAIL;
    }

    void display() {
        System.out.println("USN: " + usn + ", Name: " + name
                + ", Marks: " + (marks == -1 ? "N/A" : marks) + ", Result: " + resultStatus);
    }
}

public class Program10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter USN: ");
        String usn = sc.nextLine();
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Marks (-1 for absent): ");
        int marks = sc.nextInt();   // primitive int, autoboxed in constructor call

        Student s = new Student(usn, name, marks);
        s.display();
    }
}
