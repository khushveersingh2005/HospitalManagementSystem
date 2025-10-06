import java.util.*;

class MedicalRecord {
    private List<String> medicalEntries;

    MedicalRecord() {
        medicalEntries = new ArrayList<>();
    }

    public void addRecord(String record) {
        medicalEntries.add(record);
    }

    public List<String> retrieveRecord() {
        return medicalEntries;
    }
}

class Checkup {
    private int checkupNo;
    private boolean hasDiagnosis;

    Checkup(int checkupNo, boolean hasDiagnosis) {
        this.checkupNo = checkupNo;
        this.hasDiagnosis = hasDiagnosis;
    }

    public int retrieveType() {
        return checkupNo;
    }

    public boolean retrieveDiagnosis() {
        return hasDiagnosis;
    }
}

class Patient {
    private String patientName;
    private int patientAge;
    int checkupType;
    private MedicalRecord patientHistory;

    public Patient(String name, int age, int checkupTypeNo) {
        this.patientName = name;
        this.patientAge = age;
        this.checkupType = checkupTypeNo;
        this.patientHistory = new MedicalRecord();
    }

    public void resultsRecords(Checkup newCheckup) {
        String checkupTypeStr = switch (newCheckup.retrieveType()) {
            case 1 -> "BP";
            case 2 -> "Sugar";
            case 3 -> "Cholesterol";
            default -> "Unknown";
        };
        String record = patientName + " " + patientAge + " " + checkupTypeStr + " " + newCheckup.retrieveDiagnosis();
        patientHistory.addRecord(record);
    }

    public List<String> retrieveMedicalRecord() {
        return patientHistory.retrieveRecord();
    }

    public String getPatientName() {
        return patientName;
    }
}

class Doctor {
    private String name;
    Random rand = new Random();

    Doctor() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your name: ");
        name = sc.nextLine();
    }

    public Checkup performCheckup(int typeOfCheckup) {
        boolean hasDiagnosis = rand.nextBoolean(); // Randomly true/false
        return new Checkup(typeOfCheckup, hasDiagnosis);
    }
}

class Chemist {
    public static void providePrescription(Patient patient) {
        List<String> records = patient.retrieveMedicalRecord();
        if (records.isEmpty()) {
            System.out.println("No medical records found. Please do a checkup first.");
            return;
        }

        for (String record : records) {
            String[] data = record.split(" ");
            String type = data[2];
            String diagnosis = data[3];

            if (diagnosis.equals("false")) {
                System.out.println(type + ": No issues found.");
            } else {
                switch (type) {
                    case "BP" -> System.out.println("Prescribed: Telmisartan 40mg for BP.");
                    case "Sugar" -> System.out.println("Prescribed: Metformin 50mg for Sugar.");
                    case "Cholesterol" -> System.out.println("Prescribed: Atorvastatin 75mg for Cholesterol.");
                    default -> System.out.println("Prescribed: General medicine.");
                }
            }
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Doctor> doctors = new ArrayList<>();
        List<Patient> patients = new ArrayList<>();

        int key = 0;
        System.out.println("Welcome to Abhay's Hospital System");

        while (key != 5) {
            System.out.println("\n1. Register Doctor");
            System.out.println("2. Patient Portal");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            key = scanner.nextInt();

            switch (key) {
                case 1 -> {
                    Doctor doc = new Doctor();
                    doctors.add(doc);
                    System.out.println("Doctor registered successfully.");
                }

                case 2 -> {
                    int option = 0;
                    while (option != 5) {
                        System.out.println("\n--- Patient Portal ---");
                        System.out.println("1. Register Patient");
                        System.out.println("2. View Medical Records");
                        System.out.println("3. Perform Checkup");
                        System.out.println("4. Get Prescription");
                        System.out.println("5. Back to Main Menu");
                        System.out.print("Choose option: ");
                        option = scanner.nextInt();

                        switch (option) {
                            case 1 -> {
                                scanner.nextLine(); // buffer clear
                                System.out.print("Enter name: ");
                                String name = scanner.nextLine();
                                System.out.print("Enter age: ");
                                int age = scanner.nextInt();
                                System.out.println("Checkup Type: 1.BP 2.Sugar 3.Cholesterol");
                                int checkupType = scanner.nextInt();
                                patients.add(new Patient(name, age, checkupType));
                                System.out.println("Patient registered.");
                            }

                            case 2 -> {
                                if (patients.isEmpty()) {
                                    System.out.println("No patients found.");
                                    break;
                                }
                                for (int i = 0; i < patients.size(); i++) {
                                    System.out.println(i + ". " + patients.get(i).getPatientName());
                                }
                                System.out.print("Select patient number: ");
                                int idx = scanner.nextInt();
                                List<String> records = patients.get(idx).retrieveMedicalRecord();
                                if (records.isEmpty()) {
                                    System.out.println("No records found for this patient.");
                                } else {
                                    records.forEach(System.out::println);
                                }
                            }

                            case 3 -> {
                                if (doctors.isEmpty()) {
                                    System.out.println("No doctor registered.");
                                    break;
                                }
                                if (patients.isEmpty()) {
                                    System.out.println("No patient registered.");
                                    break;
                                }
                                for (int i = 0; i < patients.size(); i++) {
                                    System.out.println(i + ". " + patients.get(i).getPatientName());
                                }
                                System.out.print("Select patient number for checkup: ");
                                int patientIdx = scanner.nextInt();
                                Patient p = patients.get(patientIdx);
                                Checkup c = doctors.get(0).performCheckup(p.checkupType);
                                p.resultsRecords(c);
                                System.out.println("Checkup done. Record updated.");
                            }

                            case 4 -> {
                                if (patients.isEmpty()) {
                                    System.out.println("No patient registered.");
                                    break;
                                }
                                for (int i = 0; i < patients.size(); i++) {
                                    System.out.println(i + ". " + patients.get(i).getPatientName());
                                }
                                System.out.print("Select patient number for prescription: ");
                                int pIdx = scanner.nextInt();
                                Chemist.providePrescription(patients.get(pIdx));
                            }
                        }
                    }
                }

                case 5 -> System.out.println("Thank you for using the system. Goodbye!");
                default -> System.out.println("Invalid choice!");
            }
        }
    }
}
