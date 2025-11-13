package org.example.calculations;

public class Thermometer {
    int minTemp;
    int maxTemp;
    int currentTemp;

    Thermometer(){}

    Thermometer(int minTemp, int maxTemp){
        this.minTemp = minTemp;
        this.maxTemp = maxTemp;
    }
    public static Thermometer createInstance(int minTemp, int maxTemp) {
        return new Thermometer(minTemp, minTemp);
    }

    public int getCurrentTemp(){
        return currentTemp;
    }

    public void setCurrentTemp(int currentTemp){
        if(currentTemp < minTemp){
            currentTemp = minTemp;
        } else if (currentTemp > maxTemp) {
            currentTemp = maxTemp;
        }
        this.currentTemp = currentTemp;
    }
    public int addDegrees(int degrees){
        setCurrentTemp(currentTemp+degrees);
        return currentTemp;
    }
    public int subtractDegrees(int degrees){
        setCurrentTemp(currentTemp-degrees);
        return currentTemp;
    }
    public boolean isBelowZero(){
        return currentTemp<0?true:false;
    }
}