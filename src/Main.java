/* Objects, Final Variables, and Constructors
Devin Riley
CS3700 - OOP
12/09/2026 */

public class Main {

    public static void main(String[] args) {

        Student student1 = new Student(
                "Devin Allen",
                23,
                "dallen@school.net",
                "219-999-9999",
                "Freshman",
                new String[]{"Trignometry", "Biology", "English Literature"}
        );

        Student student2 = new Student(
                "Etta Riley",
                24,
                "eriley01@school.net",
                "317-933-3333",
                "Junior",
                new String[]{"Computer Science II", "Networking",
                        "Data Structures", "Discrete Math"}
        );

        Student student3 = new Student(
                "Jason Capelli",
                21,
                "jcapelli04@school.net",
                "317-444-4444",
                "Senior",
                new String[]{"Senior Project", "Physics II",
                        "Global Awareness", "Operating Systems",
                        "Discrete Math", "Data Structures"}
        );

        student1.printMe();
        student2.printMe();
        student3.printMe();
    }
}