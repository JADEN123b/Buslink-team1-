package cm.buslink;

import cm.buslink.domain.Passenger;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PassengerTest {

    // TEST 1: Accept a valid passenger
    @Test
    void shouldAcceptValidPassenger() {
        Passenger passenger = new Passenger(
            "Kelvin", "kelvin@gmail.com", "677123456", 20
        );

        assertEquals("Kelvin", passenger.getName());
    }

    // TEST 2: Reject an empty name
    @Test
    void shouldRejectEmptyName() {
        assertThrows(IllegalArgumentException.class,
            () -> new Passenger("", "kelvin@gmail.com", "677123456", 20));
    }

    // TEST 3: Reject an invalid email
    @Test
    void shouldRejectInvalidEmail() {
        assertThrows(IllegalArgumentException.class,
            () -> new Passenger("Kelvin", "invalid-email", "677123456", 20));
    }

    // TEST 4: Reject an invalid phone number
    @Test
    void shouldRejectInvalidPhone() {
        assertThrows(IllegalArgumentException.class,
            () -> new Passenger("Kelvin", "kelvin@gmail.com", "123", 20));
    }

    // TEST 5: Reject an invalid age
    @Test
    void shouldRejectInvalidAge() {
        assertThrows(IllegalArgumentException.class,
            () -> new Passenger("Kelvin", "kelvin@gmail.com", "677123456", 150));
    }

    // TEST 6: Remove spaces around email
    @Test
    void shouldTrimEmailSpaces() {
        Passenger passenger = new Passenger(
            "Kelvin", " kelvin@gmail.com ", "677123456", 20
        );

        assertEquals("kelvin@gmail.com", passenger.getEmail());
    }

    // TEST 7: Reject incorrectly formatted emails
    @Test
    void shouldRejectIncorrectEmailFormats() {
        assertThrows(IllegalArgumentException.class,
            () -> new Passenger("Kelvin", "kelvingmail.com", "677123456", 20));

        assertThrows(IllegalArgumentException.class,
            () -> new Passenger("Kelvin", "kelvin@", "677123456", 20));

        assertThrows(IllegalArgumentException.class,
            () -> new Passenger("Kelvin", "@gmail.com", "677123456", 20));
    }

    // TEST 8: Normalize phone numbers
    @Test
    void shouldNormalizePhoneNumber() {
        Passenger passenger = new Passenger(
            "Kelvin", "kelvin@gmail.com", "677-123-456", 20
        );

        assertEquals("677123456", passenger.getPhone());
    }

    // TEST 9: Accept international phone numbers
    @Test
    void shouldAcceptInternationalPhoneNumber() {
        Passenger passenger = new Passenger(
            "Kelvin", "kelvin@gmail.com", "+237677123456", 20
        );

        assertEquals("+237677123456", passenger.getPhone());
    }
}