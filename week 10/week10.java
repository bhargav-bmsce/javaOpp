
import java.util.Scanner;

enum Result {
    PASS, FAIL, ABSENT
}

class Student {
    String usn, name;
    Integer marks;
    Result status;

    void display() {
        System.out.println("USN: " + usn);
        System.out.println("Name: " + name);
        System.out.println("Marks: " + marks);
        System.out.println("Result: " + status);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Student s = new Student();

        System.out.print("Enter USN: ");
        s.usn = sc.nextLine();

        System.out.print("Enter Name: ");
        s.name = sc.nextLine();

        System.out.print("Enter Marks: ");
        int m = sc.nextInt();

        s.marks = m;


        int marks = s.marks;

        if (marks == -1)
            s.status = Result.ABSENT;
        else if (marks >= 40)
            s.status = Result.PASS;
        else
            s.status = Result.FAIL;

        System.out.println("\nStudent Result:");
        s.display();

        sc.close();
    }
}
