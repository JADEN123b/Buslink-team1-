package cm.buslink.domain;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class PassengerTest {

    @Test
    void trimsNameAndNormalizesLocalCameroonNumber() {
        Passenger passenger = new Passenger("  Ngum  ", "677 000 111");

        assertEquals("Ngum", passenger.getName());
        assertEquals("+237677000111", passenger.getPhoneNumber());
    }

    @Test
    void acceptsInternationalNumberWithFormatting() {
        Passenger passenger = new Passenger("Ngum", "+237 (677) 000-111");

        assertEquals("+237677000111", passenger.getPhoneNumber());
    }

    @Test
    void rejectsMissingName() {
        assertThrows(IllegalArgumentException.class,
                () -> new Passenger("  ", "677000111"));
    }

    @Test
    void rejectsNonCameroonMobileNumber() {
        assertThrows(IllegalArgumentException.class,
                () -> new Passenger("Ngum", "123456789"));
    }
}