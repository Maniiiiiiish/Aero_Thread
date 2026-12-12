package com.panamamatrix.memory;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class OffHeapMemoryDemoTest {

    @Test
    void allocatesAndReadsValuesFromOffHeapSegment() {
        OffHeapMemoryDemo.MemoryDemoResult result = OffHeapMemoryDemo.run(1);

        assertEquals(1024L * 1024L, result.allocatedBytes());
        assertEquals(123.5f, result.firstValue());
        assertEquals(987.25f, result.lastValue());
    }

    @Test
    void rejectsZeroAllocation() {
        assertThrows(IllegalArgumentException.class,
                () -> OffHeapMemoryDemo.run(0));
    }
}
