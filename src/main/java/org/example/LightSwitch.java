package org.example;

public class LightSwitch {

    public static void main(String[] args) {
        Light lamp = new Light();
        lamp.turnOn();
        lamp.dim();
        lamp.brighten();
        lamp.turnOff();
    }
}
