import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;

class PatientRecord<T1, T2> {
    private ArrayList<T1> patientIds = new ArrayList<>();
    private ArrayList<T2> doctors = new ArrayList<>();

    void addRecord(T1 patientID, T2 doctorAssigned) {
        patientIds.add(patientID);
        doctors.add(doctorAssigned);
    }

    void displayRecord() {
        for (int i = 0; i < patientIds.size(); i++)
            System.out.println("Patient ID: " + patientIds.get(i) + ", Doctor: " + doctors.get(i));
    }
}

public class Program11 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        PatientRecord<String, String> alnum = new PatientRecord<>();
        System.out.print("Enter alphanumeric Patient ID: ");
        String id1 = br.readLine();
        System.out.print("Enter Doctor name: ");
        String doc1 = br.readLine();
        alnum.addRecord(id1, doc1);

        PatientRecord<String, String> numeric = new PatientRecord<>();
        System.out.print("Enter numeric Patient ID: ");
        String id2 = br.readLine();
        System.out.print("Enter Doctor name: ");
        String doc2 = br.readLine();
        numeric.addRecord(id2, doc2);

        System.out.println("\n--- Alphanumeric ID Records ---");
        alnum.displayRecord();
        System.out.println("\n--- Numeric ID Records ---");
        numeric.displayRecord();
    }
}
