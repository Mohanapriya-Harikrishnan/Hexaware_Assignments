import java.util.List;

public class InsurancePremium {
    record Applicant(String name, int age, boolean smoker,
                     double weight, double height, int term) {}

    public static void main(String[] args) {
        List<Applicant> applicants = List.of(
            new Applicant("Arun", 25, false, 65, 1.75, 10),
            new Applicant("Priya", 30, true, 48, 1.70, 15),
            new Applicant("Ravi", 35, false, 80, 1.70, 10),
            new Applicant("Meena", 45, true, 90, 1.65, 20),
            new Applicant("Kumar", 46, false, 70, 1.75, 5),
            new Applicant("Divya", 55, true, 75, 1.65, 15),
            new Applicant("Anu", 60, false, 55, 1.60, 30),
            new Applicant("Raj", 65, false, 70, 1.70, 10)
        );

        batch:
        for (Applicant a : applicants) {
            if (a.age() < 18 || a.age() > 60 || a.term() < 5 || a.term() > 30
                    || !Double.isFinite(a.height()) || !Double.isFinite(a.weight())
                    || a.height() <= 0 || a.weight() <= 0) {
                System.out.println(a.name() + " | Ineligible - batch stopped");
                break batch;
            }

            double bmi = a.weight() / (a.height() * a.height());
            String category;
            double loading;
            if (bmi < 25) {
                if (bmi < 18.5) {
                    category = "Underweight";
                    loading = 0.10;
                } else {
                    category = "Normal";
                    loading = 0;
                }
            } else {
                if (bmi < 30) {
                    category = "Overweight";
                    loading = 0.15;
                } else {
                    category = "Obese";
                    loading = 0.25;
                }
            }

            double base = switch (a) {
                case Applicant p when p.age() <= 30 && p.term() <= 10 -> 5000;
                case Applicant p when p.age() <= 30 -> 7000;
                case Applicant p when p.age() <= 45 && p.term() <= 10 -> 8000;
                case Applicant p when p.age() <= 45 -> 10000;
                case Applicant p when p.age() <= 60 && p.term() <= 10 -> 12000;
                case Applicant p when p.age() <= 60 -> 15000;
                default -> throw new IllegalArgumentException("Invalid age");
            };

            double smokerLoading = a.smoker() ? 0.20 : 0.0;
            double premium = base + base * (loading + smokerLoading);
            System.out.printf(java.util.Locale.US,
                "%s | BMI: %.2f | %s | Base: %.2f | Premium: %.2f INR%n",
                a.name(), bmi, category, base, premium);
        }
    }
}
