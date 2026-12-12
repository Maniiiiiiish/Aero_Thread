package com.panamamatrix.pricing;

import java.util.SplittableRandom;

public final class MonteCarloPricer {

    /**
     * Scalar Monte Carlo estimator for a European call option.
     * Uses geometric Brownian motion and a fixed seed supplied in OptionInputs.
     */
    public PricingResult priceEuropeanCall(OptionInputs inputs) {
        long start = System.nanoTime();

        if (inputs.timeToMaturityYears() == 0.0) {
            double payoff = Math.max(inputs.spotPrice() - inputs.strikePrice(), 0.0);
            return new PricingResult(payoff, inputs.paths(), System.nanoTime() - start);
        }

        SplittableRandom random = new SplittableRandom(inputs.randomSeed());
        double drift = (inputs.riskFreeRate()
                - 0.5 * inputs.volatility() * inputs.volatility())
                * inputs.timeToMaturityYears();
        double diffusion = inputs.volatility()
                * Math.sqrt(inputs.timeToMaturityYears());
        double discount = Math.exp(-inputs.riskFreeRate()
                * inputs.timeToMaturityYears());

        double payoffSum = 0.0;

        for (long i = 0; i < inputs.paths(); i++) {
            double z = nextStandardNormal(random);
            double terminalStockPrice = inputs.spotPrice()
                    * Math.exp(drift + diffusion * z);
            double payoff = Math.max(terminalStockPrice - inputs.strikePrice(), 0.0);
            payoffSum += payoff;
        }

        double estimate = discount * (payoffSum / inputs.paths());
        long elapsed = System.nanoTime() - start;

        return new PricingResult(estimate, inputs.paths(), elapsed);
    }

    // Box-Muller transform: produces one standard normally distributed value.
    private double nextStandardNormal(SplittableRandom random) {
        double u1 = Math.max(random.nextDouble(), 1.0e-12);
        double u2 = random.nextDouble();
        return Math.sqrt(-2.0 * Math.log(u1))
                * Math.cos(2.0 * Math.PI * u2);
    }
}
