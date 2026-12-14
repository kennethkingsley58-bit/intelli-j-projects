import AirConditioner.AirConditioner;
import org.junit.jupiter.api.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class AirConditionerTest{

    @Test
    public void testThatTheAcCanTurnOn(){
        AirConditioner ac = new AirConditioner();

        ac.turnOn();
        assertTrue(ac.isOn());
    }

    @Test
    public void testThatTheAcCanTurnOff(){
        AirConditioner ac = new AirConditioner();

        ac.turnOn();
        ac.turnOff();
        assertFalse(ac.isOn());
    }

    @Test
    public void testThatTheAcCIsIncreased(){
        AirConditioner ac = new AirConditioner();

        ac.turnOn();
        ac.increaseAcTemperature();
        assertEquals(21, ac.temperature());
    }

    @Test
    public void testThatTheAcIsDecreased(){
        AirConditioner ac = new AirConditioner();

        ac.turnOn();
        ac.decreaseAcTemperature();
        assertEquals(19, ac.temperature());
    }

    @Test
    public void testThatTheTemperatureShouldNotBeMoreThanThirty(){
        AirConditioner ac = new AirConditioner();

        ac.turnOn();
        for (int index = 0; index < 10; index++) {
            ac.increaseAcTemperature();
        }
        assertEquals(30, ac.temperature());
    }

    @Test
    public void testThatTheTemperatureShouldNotBeLessThanSixteen(){
        AirConditioner ac = new AirConditioner();

        ac.turnOn();
        for (int index = 0; index < 10; index++) {
            ac.decreaseAcTemperature();
        }
        assertEquals(16, ac.temperature());
    }

}