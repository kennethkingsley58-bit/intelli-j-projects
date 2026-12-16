import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class GeoPoliticalZoneTest {

  private StateConfirmation stateConfirmation;

    @BeforeEach
    public void setup() {
        stateConfirmation = new StateConfirmation();
    }

    @Test
    public void testThatWhenIGetAState_GeopoliticalZoneIsReturned() {
        String state = "Gombe";
        String geopoliticalZone = stateConfirmation.check(state);
        assertEquals("NORTHEAST", geopoliticalZone);
    }

    @Test
    public void testThatWhenIGetAnInvalidState_ErrorIsThrown() {
        String state = "Alabama";

        try {
            stateConfirmation.check(state);
            fail("Expected an IllegalArgumentException to be thrown");
        } catch (IllegalArgumentException me) {
            assertEquals("State Not Found", me.getMessage());
        }
    }
}