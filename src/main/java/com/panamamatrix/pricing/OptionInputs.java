package com.panamamatrix.pricing;

public record OptionInputs(
        double spotPrice,
        double strikePrice,
        double riskFreeRate,
        double volatility,
        double timeToMaturityYears,
        long paths,
        long randomSeed
) {
    public OptionInputs {
        if (spotPrice <= 0 || strikePrice <= 0) {
            throw new IllegalArgumentException("Spot and strike prices must be positive.");
        }
        if (volatility < 0 || timeToMaturityYears < 0) {
            throw new IllegalArgumentException("Volatility and time to maturity cannot be negative.");
        }
        if (paths <= 0) {
            throw new IllegalArgumentException("Simulation paths must be positive.");
        }
    }
}
