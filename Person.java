public class Person {
    protected String name;
    protected int age;

    // Constructor
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Method
    public void introduce() {
        System.out.println("Hi, my name is " + name + " and I am " + age + " years old.");
    }

    // Main for testing
    public static void main(String[] args) {
        Person p = new Person("Alice", 20);
        p.introduce();
    }
Save Files
Choose what you want to save in your local machine

Save Files
}