package cm.buslink.domain;

public class Passenger {

    private String name;
    private String email;
    private String phone;
    private int age;

    // Constructor
    public Passenger(String name, String email,
                     String phone, int age) {

        setName(name);
        setEmail(email);
        setPhone(phone);
        setAge(age);
    }

    // Validate name
    public void setName(String name) {

        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Passenger name cannot be empty"
            );
        }

        this.name = name.trim();
    }

    // Validate email
    public void setEmail(String email) {

       if (email == null ||
    !email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {

    throw new IllegalArgumentException("Invalid email address");
} 

        this.email = email;
    }

    // Validate phone
    public void setPhone(String phone) {

        if (phone == null ||
            !phone.matches("\\+?[0-9]{9,15}")) {

            throw new IllegalArgumentException(
                "Invalid phone number"
            );
        }

        this.phone = phone;
    }

    // Validate age
    public void setAge(int age) {

        if (age < 1 || age > 120) {
            throw new IllegalArgumentException(
                "Invalid passenger age"
            );
        }

        this.age = age;
    }

    // Getters
    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public int getAge() {
        return age;
    }
}