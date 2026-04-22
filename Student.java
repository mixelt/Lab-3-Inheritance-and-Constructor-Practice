public class Student extends Person {
    private String school;

    // Constructor
    public Student(String name, int age, String school) {
        super(name, age);
        this.school = school;
    }

    // Override introduce()
    @Override
    public void introduce() {
        super.introduce();
        System.out.println("I attend " + school + ".");
    }

    public static void main(String[] args) {
        Student s = new Student("Bob", 18, "Central High");
        s.introduce();
    }
}