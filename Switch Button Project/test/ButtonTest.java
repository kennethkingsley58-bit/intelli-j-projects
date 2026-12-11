
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ButtonTest {

    @Test
    public void testThatTheDeviceButtonStartWithOff() {
        Button button = new Button();

        assertEquals("Off", button.getState());
    }

    @Test
    public void testThatPressingItWhenItsOffTurnItToOn() {
        Button button = new Button();

        button.press();
        assertEquals("Auto Off", button.getState());
    }

    @Test
    public void testThatPressingItWhenItsOnTurnItToAutoOn(){
        Button button = new Button();

        button.press();
        button.press();
        assertEquals("On", button.getState());
    }

    @Test
    public void testThatPressingItWhenItIsAutoOnTurnItToOff(){
        Button button = new Button();

        button.press();
        button.press();
        assertEquals("Off", button.getState());
    }

}
