import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class SetterHelperMethodsTest {
    @Test

    void isMissing_true_whenNull() {
        assertTrue(SetterHelperMethods.isMissing(null));
    
    }
    void isMissing_throws_whenEmpty() {
        assertTrue(SetterHelperMethods.isMissing(""));
    
    }
    void isMissing_true_whenBlank() {
        assertTrue(SetterHelperMethods.isMissing(" "));
    
    }

   @Test
    void testParseBoolean() {

    }

    @Test
    void testParseDate() {

    }

    @Test
    void testParseInt() {


    }

}
