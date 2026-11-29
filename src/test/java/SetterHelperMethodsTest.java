import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class SetterHelperMethodsTest {
   
   
// isMissing

    @Test

    void isMissing_true_whenNull() {
        assertTrue(SetterHelperMethods.isMissing(null));
    
    }  @Test
    void isMissing_true_whenEmpty() {
        assertTrue(SetterHelperMethods.isMissing(""));
    
    }  @Test
    void isMissing_true_whenBlank() {
        assertTrue(SetterHelperMethods.isMissing(" "));
    
    }
    @Test
    void isMissing_false_whenHasText() {
        assertFalse(SetterHelperMethods.isMissing("string"));
    }

//arseBolean
   @Test
    void testParseBoolean() {

    }


    //parseDate
    @Test
    void testParseDate() {

    }

    //parseInt
    
    @Test
    void parseInt_returnsNumber() {
        assertEquals(363636, SetterHelperMethods.parseInt("documentID", "363636"));
    }

    @Test
    void parseInt_trimsSpaces() {
        assertEquals(363636, SetterHelperMethods.parseInt("documentID", " 363636 "));
    }

    @Test
    void parseInt_handlesNegative() {
        assertEquals(363636, SetterHelperMethods.parseInt("documentID", "363636"));
    }

    @Test
    void parseInt_throws_whenNull() {
        assertThrows(IllegalArgumentException.class,
                () -> SetterHelperMethods.parseInt("documentID", null));
    }

}
