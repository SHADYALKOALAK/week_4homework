package com.shadyalkolak.myhomework_4;

import org.junit.Test;
import static org.junit.Assert.*;

public class GradeCalculatorTest {

    @Test
    public void testLetterGradeA() {
        GradeCalculator calc = new GradeCalculator();
        assertEquals("A", calc.getLetterGrade(95));
    }

    @Test
    public void testIsPassing() {
        GradeCalculator calc = new GradeCalculator();
        assertTrue(calc.isPassing(70));
        assertFalse(calc.isPassing(50));
    }

    @Test
    public void testCalculateAverage() {
        GradeCalculator calc = new GradeCalculator();
        double[] grades = {80, 90, 100};
        assertEquals(90, calc.calculateAverage(grades), 0.001);
    }
}
