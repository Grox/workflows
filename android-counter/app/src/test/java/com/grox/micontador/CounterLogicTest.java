package com.grox.micontador;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public final class CounterLogicTest {
    @Test
    public void incrementAddsOne() {
        assertEquals(8, CounterLogic.increment(7));
    }

    @Test
    public void decrementSubtractsOne() {
        assertEquals(6, CounterLogic.decrement(7));
    }

    @Test
    public void incrementDoesNotOverflow() {
        assertEquals(Integer.MAX_VALUE, CounterLogic.increment(Integer.MAX_VALUE));
    }

    @Test
    public void decrementDoesNotUnderflow() {
        assertEquals(Integer.MIN_VALUE, CounterLogic.decrement(Integer.MIN_VALUE));
    }
}
