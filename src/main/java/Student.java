import java.time.LocalDate;

public class Student {

    private String id;
    private String name;
    private String address;
    private LocalDate enrollmentDate;
    private int creditHours;

    public Student(String id, String name, String address, LocalDate enrollmentDate) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.enrollmentDate = enrollmentDate;
        this.creditHours = 0; 
    }

    public Student() {
    }

    // Getters e Setters

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public LocalDate getEnrollmentDate() {
        return enrollmentDate;
    }

    public void setEnrollmentDate(LocalDate enrollmentDate) {
        this.enrollmentDate = enrollmentDate;
    }

    public int getCreditHours() {
        return creditHours;
    }

    public void setCreditHours(int creditHours) {
        this.creditHours = creditHours;
    }

    // Método específico 
    public void addCreditHours(int credits) {
        this.creditHours += credits;
    }

    @Override
        public String toString() {
            return "Student{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", address='" + address + '\'' +
                ", enrollmentDate=" + enrollmentDate +
                ", creditHours=" + creditHours +
                '}';
        }
}