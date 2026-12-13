
import java.util.*;

class Student {
    String usn, name, branch;
    double cgpa;

    Student(String usn, String name, String branch, double cgpa) {
        this.usn = usn;
        this.name = name;
        this.branch = branch;
        this.cgpa = cgpa;
    }

    void display() {
        System.out.println(usn + " " + name + " " +
                branch + " " + cgpa);
    }
}

public class Main {
    public static void main(String[] args) {

        ArrayList<Student> list = new ArrayList<>();
        HashMap<String, Student> map = new HashMap<>();

        Student s1 = new Student("001", "Rahul", "CSE", 8.5);
        Student s2 = new Student("002", "Arjun", "ISE", 9.0);

        list.add(s1);
        list.add(s2);

        map.put(s1.usn, s1);
        map.put(s2.usn, s2);

        String key = "001";

        if (map.containsKey(key)) {
            System.out.println("Student Found:");
            map.get(key).display();
        } else {
            System.out.println("Student Not Found");
        }

      
        list.remove(s1);
        map.remove(s1.usn);

        System.out.println("\nRegistered Students:");


        Iterator<Student> it = list.iterator();

        while (it.hasNext()) {
            it.next().display();
        }
    }
}
