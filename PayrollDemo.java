public class PayrollDemo {
    public static void main(String[] args) {
        Employee e1 = new Employee("John", 50000, 5000);
        Employee e2 = new Employee("Mary", 60000, 7000);

        e1.printPaySlip();
        e2.printPaySlip();
    }
}
