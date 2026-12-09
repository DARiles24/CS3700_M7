public class Student {

    private static final int MAX_COURSES = 6;

    private final String name;
    private final int age;
    private final String email;
    private final String phoneNumber;
    private final String stage;
    private final String[] registeredCourses;

    public Student(String name, int age, String email,
                   String phoneNumber, String stage,
                   String[] registeredCourses) {

        if (registeredCourses.length > MAX_COURSES) {
            throw new IllegalArgumentException(
                    "A student cannot register for more than six courses."
            );
        }

        this.name = name;
        this.age = age;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.stage = stage;
        this.registeredCourses = registeredCourses.clone();
    }

    public void printMe() {
        System.out.println("Student Information");
        System.out.println("---------------------------");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Email: " + email);
        System.out.println("Phone Number: " + phoneNumber);
        System.out.println("Stage: " + stage);

        System.out.println("Registered Courses: ");

        for (String course : registeredCourses) {
            System.out.println("  - " + course);
        }

        System.out.println("Total Courses: " + registeredCourses.length);
        System.out.println();
    }
}
