package org.example.calculations;

import org.junit.Assert;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Test;

import static org.junit.Assert.*;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ThermometerTest {
    Thermometer thermometer;
    @BeforeEach
    void init() {
        thermometer = new Thermometer(-20, 20);
        thermometer. setCurrentTemp(0);
    }

    @RepeatedTest(10)
    @DisplayName("Test adding degrees")
    void testIsNotBelowZero(){
        assertNotEquals(true, thermometer.isBelowZero());
    }

    @Test
    @DisplayName("Test setting degrees")
    void testSettingCurrentTemperature() {
        for(int i = -50; i < 50; i++){
            thermometer.setCurrentTemp(i);
            assertTrue(thermometer.getCurrentTemp() >= thermometer.minTemp
                    && thermometer.getCurrentTemp() <= thermometer.maxTemp);
            assertFalse(thermometer.getCurrentTemp() < thermometer.minTemp
                    && thermometer.getCurrentTemp() > thermometer.maxTemp);
        }
    }

    @Test
    @DisplayName("Test adding degrees")
    void testAddingDegrees(){
        for(int i = -50; i < 50; i++){
            assertNotNull(thermometer.addDegrees(i));
        }
    }

    @Test
    @DisplayName("Test getting current temp of new Thermometer")
    void testInstatiatingThermometer(){
        Thermometer thermometer1 = new Thermometer();
        assertNull("thermometer1 is not null", thermometer1);
    }
}
