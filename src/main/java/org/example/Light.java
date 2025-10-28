package org.example;

public class Light {

    private boolean isOn;
    private int brightness;

    public Light() {
        isOn = false;
        brightness = 0;
    }

    public void turnOn() {
        isOn = true;
        brightness = 100;
        System.out.println("The light is ON");
    }

    public void turnOff() {
        isOn = false;
        brightness = 0;
        System.out.println("The light is OFF");
    }

    public void dim() {
        if (isOn && brightness > 0) {
            brightness -= 10;
            if (brightness < 0) brightness = 0;
            System.out.println("The light is dimmed. Brightness: " + brightness + "%");
        } else {
            System.out.println("The light is OFF");
        }
    }

    public void brighten() {
        if (isOn) {
            brightness += 10;
            if (brightness > 100) brightness = 100;
            System.out.println("The light is brighter. Brightness: " + brightness + "%");
        } else {
            System.out.println("Turn the light on");
        }
    }
}
