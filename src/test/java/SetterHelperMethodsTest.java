import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;

public class SetterHelperMethodsTest {

    // isMissing

    @Test

    void isMissing_true_whenNull() {
        assertTrue(SetterHelperMethods.isMissing(null));

    }

    @Test
    void isMissing_true_whenEmpty() {
        assertTrue(SetterHelperMethods.isMissing(""));

    }

    @Test
    void isMissing_true_whenBlank() {
        assertTrue(SetterHelperMethods.isMissing(" "));

    }

    @Test
    void isMissing_false_whenHasText() {
        assertFalse(SetterHelperMethods.isMissing("string"));
    }

    // ParseBolean
   
    @Test
    void parseBoolean_true() {
        assertTrue(SetterHelperMethods.parseBoolean("priorityRequest", "true"));
    }

    @Test
    void parseBoolean_false() {
        assertFalse(SetterHelperMethods.parseBoolean("priorityRequest", "false"));
    }

    @Test
    void parseBoolean_ignoresCaseAndSpaces() {
        assertTrue(SetterHelperMethods.parseBoolean("priorityRequest", " TRUE "));
    }

    @Test
    void parseBoolean_throws_whenNull() {
        assertThrows(IllegalArgumentException.class,
                () -> SetterHelperMethods.parseBoolean("priorityRequest", null));
    }

    @Test
    void parseBoolean_throws_whenString() {
        assertThrows(IllegalArgumentException.class,
                () -> SetterHelperMethods.parseBoolean("priorityRequest", "correct"));
    }


    // parseDate

    @Test
    void parseDate_keepsOnlyTheDate() {
        assertEquals(LocalDate.of(1984, 01, 01),
                SetterHelperMethods.parseDate("tabledDate", "1984-01-01T00:00:00+00:00"));
    }

    @Test
    void parseDate_throws_whenNull() {
        assertThrows(IllegalArgumentException.class,
                () -> SetterHelperMethods.parseDate("tabledDate", null));
    }

    @Test
    void parseDate_throws_whenNotADate() {
        assertThrows(IllegalArgumentException.class,
                () -> SetterHelperMethods.parseDate("tabledDate", "string"));
    }

    @Test
    void parseDate_throws_whenNoTimePart() {
        assertThrows(IllegalArgumentException.class,
                () -> SetterHelperMethods.parseDate("tabledDate", "1994-06-06"));
    }

    // parseInt

    @Test
    void parseInt_returnsNumber() {
        assertEquals(363636, SetterHelperMethods.parseInt("documentID", "363636"));
    }

    @Test
    void parseInt_trimsSpaces() {
        assertEquals(363636, SetterHelperMethods.parseInt("documentID", " 363636 "));
    }

    @Test // TODO is this needed?
    void parseInt_handlesNegative() {
        assertEquals(-63636, SetterHelperMethods.parseInt("documentID", "-63636"));
    }

    @Test
    void parseInt_throws_whenNull() {
        assertThrows(IllegalArgumentException.class,
                () -> SetterHelperMethods.parseInt("documentID", null));
    }

}
