package cm.buslink.domain;

/**
 * A passenger who can be associated with a BusLink booking.
 */
public final class Passenger {

    private final String name;
    private final String phoneNumber;

    public Passenger(String name, String phoneNumber) {
        this.name = validateName(name);
        this.phoneNumber = validatePhoneNumber(phoneNumber);
    }

    private static String validateName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Passenger name cannot be empty");
        }
        return name.trim();
    }

    private static String validatePhoneNumber(String phoneNumber) {
        if (phoneNumber == null || phoneNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Passenger phone number cannot be empty");
        }
        return phoneNumber.trim();
    }

    public String getName() {
        return name;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }
}