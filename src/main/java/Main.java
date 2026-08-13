import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        // Lista de estudantes 
        List<Student> students = new ArrayList<>();

        Student s1 = new Student("S001", "Ana Souza", "Rua das Flores, 123", LocalDate.of(2023, 2, 15));
        Student s2 = new Student("S002", "Bruno Lima", "Av. Central, 456", LocalDate.of(2022, 8, 1));
        Student s3 = new Student("S003", "Carla Nunes", "Rua Nova, 789", LocalDate.of(2024, 3, 10));

        students.add(s1);
        students.add(s2);
        students.add(s3);

        s1.addCreditHours(4);
        s2.addCreditHours(8);

        List<CourseRegistration> registrations = new ArrayList<>();

        CourseRegistration r1 = new CourseRegistration("MC102", "S001", 4, 8.5);
        CourseRegistration r2 = new CourseRegistration("MC202", "S002", 4, 7.0);
        CourseRegistration r3 = new CourseRegistration("F129", "S001", 4, 9.2);
        CourseRegistration r4 = new CourseRegistration("MC102", "S003", 4, 6.5);

        registrations.add(r1);
        registrations.add(r2);
        registrations.add(r3);
        registrations.add(r4);

        System.out.println("=== Estudantes ===");
        for (Student s : students) {
            System.out.println(s);
        }

        System.out.println("\n=== Matrículas ===");
        for (CourseRegistration r : registrations) {
            System.out.println(r);
        }
    }
}