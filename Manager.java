public class Manager extends Employee {
    private int teamSize;

    // Constructor
    public Manager(String name, int age, double salary, int teamSize) {
        super(name, age, salary);
        this.teamSize = teamSize;
    }

    // Override displaySalary()
    @Override
    public void displaySalary() {
        super.displaySalary();
        System.out.println("I manage a team of " + teamSize + " people.");
    }

    public static void main(String[] args) {
        Employee e = new Employee("Dave", 28, 60000);
        Manager m = new Manager("Eve", 40, 90000, 5);

        e.displaySalary();
        m.displaySalary();
    }
}