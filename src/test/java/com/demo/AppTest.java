package com.demo;

import org.junit.Test;
import static org.junit.Assert.*;

public class AppTest {

    @Test
    public void testAdd() {
        App c = new App();
        assertEquals(5, c.add(2, 3));
    }

    @Test
    public void testSub() {
        App c = new App();
        assertEquals(1, c.sub(3, 2));
    }

    @Test
    public void testMul() {
        App c = new App();
        assertEquals(6, c.mul(2, 3));
    }

    @Test
    public void testDiv() {
        App c = new App();
        assertEquals(2.0, c.div(6, 3), 0.0001);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testDivByZero() {
        App c = new App();
        c.div(5, 0);
    }
}
