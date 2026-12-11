package AirConditioner;
public class AirConditioner{

    private boolean isOn = false;
    private int temperature = 20;

    public void turnOn() {
        isOn = true;
    }

    public void turnOff() {
        isOn = false;
    }

    public boolean isOn() {
        return isOn;
    }

    public void increaseAcTemperature() {
        if (isOn && temperature < 30) {
            temperature++;
        }
    }

    public void decreaseAcTemperature() {
        if (isOn && temperature > 16) {
            temperature--;
        }
    }

    public int temperature() {
        return temperature;
    }
}