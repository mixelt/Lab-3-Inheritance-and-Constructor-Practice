public class TestPolymorphism {
    public static void main(String[] args) {
        Person[] people = new Person[3];

        people[0] = new Person("Alice", 20);
        people[1] = new Student("Bob", 18, "Central High");
        people[2] = new Employee("Carol", 30, 55000);

        for (Person p : people) {
            p.introduce(); // Polymorphism in action
            System.out.println();
        }
    }
}