package com.panamamatrix.pricing;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MonteCarloPricerTest {

    @Test
    void producesRepeatableFiniteNonNegativeEstimate() {
        OptionInputs inputs = new OptionInputs(
                100.0, 100.0, 0.05, 0.20, 1.0, 50_000, 42L
        );

        MonteCarloPricer pricer = new MonteCarloPricer();
        PricingResult first = pricer.priceEuropeanCall(inputs);
        PricingResult second = pricer.priceEuropeanCall(inputs);

        assertTrue(Double.isFinite(first.estimatedPrice()));
        assertTrue(first.estimatedPrice() >= 0.0);
        assertEquals(first.estimatedPrice(), second.estimatedPrice(), 1.0e-12);
        assertEquals(50_000, first.paths());
    }

    @Test
    void expiryDateReturnsImmediateIntrinsicValue() {
        OptionInputs inputs = new OptionInputs(
                110.0, 100.0, 0.05, 0.20, 0.0, 100, 42L
        );

        PricingResult result = new MonteCarloPricer().priceEuropeanCall(inputs);

        assertEquals(10.0, result.estimatedPrice(), 1.0e-12);
    }

    @Test
    void rejectsInvalidPathCount() {
        assertThrows(IllegalArgumentException.class,
                () -> new OptionInputs(100, 100, 0.05, 0.2, 1, 0, 1));
    }
}
