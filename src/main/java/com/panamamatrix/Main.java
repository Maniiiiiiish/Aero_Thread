package com.panamamatrix;

import com.panamamatrix.memory.OffHeapMemoryDemo;
import com.panamamatrix.pricing.MonteCarloPricer;
import com.panamamatrix.pricing.OptionInputs;
import com.panamamatrix.pricing.PricingResult;

public class Main {

    public static void main(String[] args) {
        long memorySizeMb = 1;
        long paths = 100_000;

        for (String arg : args) {
            if (arg.startsWith("--size-mb=")) {
                memorySizeMb = Long.parseLong(arg.substring("--size-mb=".length()));
            } else if (arg.startsWith("--paths=")) {
                paths = Long.parseLong(arg.substring("--paths=".length()));
            } else {
                throw new IllegalArgumentException("Unknown argument: " + arg);
            }
        }

        if (memorySizeMb <= 0) {
            throw new IllegalArgumentException("--size-mb must be greater than zero.");
        }
        if (paths <= 0) {
            throw new IllegalArgumentException("--paths must be greater than zero.");
        }

        System.out.println("==========================================");
        System.out.println("             PANAMAMATRIX");
        System.out.println("     Week 1 – Project Foundation");
        System.out.println("==========================================");

        System.out.println("\n[1] OFF-HEAP MEMORY DEMONSTRATION");
        OffHeapMemoryDemo.run(memorySizeMb);

        System.out.println("\n[2] SCALAR MONTE CARLO BASELINE");
        OptionInputs inputs = new OptionInputs(
                100.0, 100.0, 0.05, 0.20, 1.0, paths, 42L
        );
        PricingResult result = new MonteCarloPricer().priceEuropeanCall(inputs);

        System.out.printf("Simulation paths : %,d%n", result.paths());
        System.out.printf("Estimated price  : %.6f%n", result.estimatedPrice());
        System.out.printf("Elapsed time     : %.3f ms%n", result.elapsedNanos() / 1_000_000.0);
        System.out.printf("Throughput       : %.2f paths/second%n", result.pathsPerSecond());

        System.out.println("\nWeek 1 demonstration completed.");
    }
}
