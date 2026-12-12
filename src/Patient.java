
public class Patient {

    public static final int MAX_AGE = 130;

    private final int id;
    private final String name;
    private final int age;

    public Patient(int id, String name, int age) {
        if (id < 0) {
            throw new IllegalArgumentException("Patient id cannot be negative: " + id);
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Patient name cannot be empty");
        }
        if (age < 0 || age > MAX_AGE) {
            throw new IllegalArgumentException("Age must be between 0 and " + MAX_AGE + ": " + age);
        }
        this.id = id;
        this.name = name.trim();
        this.age = age;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int getAge() { return age; }

    @Override
    public String toString() {
        return String.format("#%d %s (age %d)", id, name, age);
    }
}
