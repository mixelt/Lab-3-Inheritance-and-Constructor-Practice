public class Employee extends Person {
    protected double salary;

    // Constructor
    public Employee(String name, int age, double salary) {
        super(name, age);
        this.salary = salary;
    }

    // Method
    public void displaySalary() {
        System.out.println("My salary is $" + salary);
    }

    public static void main(String[] args) {
        Employee e = new Employee("Carol", 30, 55000);
        e.introduce();
        e.displaySalary();
    }
}