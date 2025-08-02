import java.util.Scanner;
class Patient {
    String patientName;
    double height;
    double weight;

    Patient(String name, double height, double weight) {
        patientName = name;
        this.height = height;
        this.weight = weight;
    }

    double BMIcalculator() {
        double BMI = weight / (height * height);
        return BMI;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("ENTER NAME");
        String n2=sc.nextLine();
        System.out.println("ENTER HEIGHT");
        double h=sc.nextDouble();
        System.out.println("ENTER WEIGHT");
        double w=sc.nextDouble();

        Patient p = new Patient(n2, h, w);
        double n = p.BMIcalculator();
        System.out.println(n);
    }
}