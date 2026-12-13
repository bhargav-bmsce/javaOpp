
import java.io.BufferedReader;
import java.io.InputStreamReader;

class PatientRecord<T1, T2> {
    T1 patientID;
    T2 doctorAssigned;

    void addRecord(T1 id, T2 doctor) {
        patientID = id;
        doctorAssigned = doctor;
    }

    void displayRecord() {
        System.out.println("Patient ID: " + patientID);
        System.out.println("Doctor: " + doctorAssigned);
    }
}

public class Main {
    public static void main(String[] args) throws Exception {

        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in));

        PatientRecord<String, String> p1 =
                new PatientRecord<>();

        PatientRecord<String, String> p2 =
                new PatientRecord<>();

        System.out.print("Enter Patient 1 ID: ");
        String id1 = br.readLine();

        System.out.print("Enter Doctor Name: ");
        String d1 = br.readLine();

        System.out.print("Enter Patient 2 ID: ");
        String id2 = br.readLine();

        System.out.print("Enter Doctor Name: ");
        String d2 = br.readLine();

        p1.addRecord(id1, d1);
        p2.addRecord(id2, d2);

        System.out.println("\nPatient Records:");

        p1.displayRecord();
        p2.displayRecord();
    }
}
