package com.panamamatrix.pricing;

public record PricingResult(double estimatedPrice, long paths, long elapsedNanos) {

    public double pathsPerSecond() {
        if (elapsedNanos <= 0) {
            return 0.0;
        }
        return paths * 1_000_000_000.0 / elapsedNanos;
    }
}
