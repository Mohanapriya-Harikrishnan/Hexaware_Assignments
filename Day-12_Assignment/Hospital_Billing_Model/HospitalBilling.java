enum VisitType { OUTPATIENT, INPATIENT, EMERGENCY }

class Patient {
    private final String name;
    Patient(String name) { this.name = name; }
    String getName() { return name; }
}

class Doctor {
    private final String name;
    Doctor(String name) { this.name = name; }
    String getName() { return name; }
}

abstract class Visit {
    private final String visitId;
    private final Patient patient;
    private final Doctor doctor;
    private final VisitType type;
    private final int department, month;
    protected final double consultation, medicine;

    Visit(String id, Patient patient, Doctor doctor, VisitType type,
          int department, int month, double consultation, double medicine) {
        this.visitId = id;
        this.patient = patient;
        this.doctor = doctor;
        this.type = type;
        this.department = department;
        this.month = month;
        this.consultation = consultation;
        this.medicine = medicine;
    }

    public abstract double calculateBill();

    // Overloading: same method name, different parameter list.
    public double calculateBill(double discountPercent) {
        if (discountPercent < 0 || discountPercent > 100)
            throw new IllegalArgumentException("Invalid discount");
        return calculateBill() * (1 - discountPercent / 100);
    }

    int getDepartment() { return department; }
    int getMonth() { return month; }

    void printBill(double amount) {
        System.out.printf("%-6s %-10s %-12s %-12s %10.2f%n",
                visitId, patient.getName(), doctor.getName(), type, amount);
    }
}

class OutPatientVisit extends Visit {
    OutPatientVisit(String id, Patient p, Doctor d, int dept, int month,
                    double fee, double medicine) {
        super(id, p, d, VisitType.OUTPATIENT, dept, month, fee, medicine);
    }
    @Override
    public double calculateBill() { return consultation + medicine; }
}

class InPatientVisit extends Visit {
    private final int days;
    private final double dailyCharge;
    InPatientVisit(String id, Patient p, Doctor d, int dept, int month,
                   double fee, double medicine, int days, double dailyCharge) {
        super(id, p, d, VisitType.INPATIENT, dept, month, fee, medicine);
        this.days = days;
        this.dailyCharge = dailyCharge;
    }
    @Override
    public double calculateBill() {
        return consultation + medicine + days * dailyCharge;
    }
}

class EmergencyVisit extends Visit {
    EmergencyVisit(String id, Patient p, Doctor d, int dept, int month,
                   double fee, double medicine) {
        super(id, p, d, VisitType.EMERGENCY, dept, month, fee, medicine);
    }
    @Override
    public double calculateBill() { return (consultation + medicine) * 1.20; }
}

public class HospitalBilling {
    public static void main(String[] args) {
        String[] departments = {"General", "Cardiology", "Emergency"};
        double[][] totals = new double[departments.length][12];
        Doctor general = new Doctor("Dr. Ravi");
        Doctor cardio = new Doctor("Dr. Meena");
        Doctor emergency = new Doctor("Dr. Arun");

        Visit[] visits = {
            new OutPatientVisit("V101", new Patient("Anu"), general, 0, 1, 500, 300),
            new InPatientVisit("V102", new Patient("Kumar"), cardio, 1, 1, 1000, 1500, 3, 2000),
            new EmergencyVisit("V103", new Patient("Priya"), emergency, 2, 1, 1500, 1000),
            new OutPatientVisit("V104", new Patient("Divya"), general, 0, 2, 600, 400),
            new InPatientVisit("V105", new Patient("Rahul"), cardio, 1, 2, 1200, 1800, 2, 2500),
            new EmergencyVisit("V106", new Patient("Neha"), emergency, 2, 2, 2000, 500)
        };

        System.out.println("HOSPITAL BILL SUMMARY (INR)");
        System.out.printf("%-6s %-10s %-12s %-12s %10s%n", "ID", "Patient", "Doctor", "Type", "Amount");
        double grandTotal = 0;
        for (Visit visit : visits) {
            double bill = visit.calculateBill();
            visit.printBill(bill);
            totals[visit.getDepartment()][visit.getMonth() - 1] += bill;
            grandTotal += bill;
        }
        System.out.printf("Grand total: %.2f%n", grandTotal);
        System.out.println("\nDEPARTMENT-WISE MONTHLY TOTALS (INR)");
        System.out.printf("%-15s %12s %12s%n", "Department", "January", "February");
        for (int i = 0; i < departments.length; i++) {
            System.out.printf("%-15s %12.2f %12.2f%n", departments[i], totals[i][0], totals[i][1]);
        }
        System.out.printf("\nV101 with 10%% discount: %.2f%n", visits[0].calculateBill(10));
    }
}
