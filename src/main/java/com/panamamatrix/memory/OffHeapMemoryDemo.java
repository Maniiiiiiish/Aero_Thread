package com.panamamatrix.memory;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import java.lang.foreign.ValueLayout;

public final class OffHeapMemoryDemo {

    private OffHeapMemoryDemo() {
    }

    public static MemoryDemoResult run(long sizeInMiB) {
        if (sizeInMiB <= 0) {
            throw new IllegalArgumentException("Memory size must be greater than zero.");
        }

        long bytes = Math.multiplyExact(sizeInMiB, 1024L * 1024L);

        try (Arena arena = Arena.ofConfined()) {
            MemorySegment segment = arena.allocate(bytes);

            // Demonstrate raw float access at the start and at the final valid float slot.
            long lastFloatOffset = bytes - Float.BYTES;
            float firstValue = 123.5f;
            float lastValue = 987.25f;

            segment.set(ValueLayout.JAVA_FLOAT, 0, firstValue);
            segment.set(ValueLayout.JAVA_FLOAT, lastFloatOffset, lastValue);

            float firstRead = segment.get(ValueLayout.JAVA_FLOAT, 0);
            float lastRead = segment.get(ValueLayout.JAVA_FLOAT, lastFloatOffset);

            System.out.printf("Requested size   : %,d MiB%n", sizeInMiB);
            System.out.printf("Segment size     : %,d bytes%n", segment.byteSize());
            System.out.printf("First float      : %.2f%n", firstRead);
            System.out.printf("Last float       : %.2f%n", lastRead);
            System.out.println("Arena will close and release its associated native memory.");

            return new MemoryDemoResult(segment.byteSize(), firstRead, lastRead);
        }
    }

    public record MemoryDemoResult(long allocatedBytes, float firstValue, float lastValue) {
    }
}
