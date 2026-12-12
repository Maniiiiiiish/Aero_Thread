# Problem Statement – PanamaMatrix

## 1. Background
Financial institutions and trading organisations process large numerical datasets when valuing options and analysing investment portfolios. Pricing models and simulation techniques can require repeated calculations over many possible market outcomes.

## 2. Problem
A conventional Java implementation can incur memory-management overhead when it creates and manages large numbers of short-lived objects. In addition, a straightforward scalar numerical loop processes values one at a time and does not explicitly use the CPU's SIMD vector-processing capabilities.

These issues make it important to investigate memory-efficient data handling and hardware-aware numerical computation for quantitative workloads.

## 3. Problem statement
How can a Java-based quantitative pricing engine manage large numerical datasets outside the normal Java heap and prepare financial calculations for efficient execution on modern CPU hardware, while maintaining correct and testable pricing results?

## 4. Proposed solution
PanamaMatrix will use Java's Foreign Function & Memory API to allocate and access native memory through controlled memory segments. It will implement a scalar Monte Carlo pricing baseline and measure its output and execution time. In a later milestone, the team will investigate the Vector API and compare vectorised calculations against the scalar baseline.

## 5. Week 1 scope
- Demonstrate off-heap allocation using `Arena` and `MemorySegment`.
- Write and read floating-point values through `ValueLayout`.
- Implement a scalar Monte Carlo estimate for a European call option.
- Record simulation path count, estimated price, and elapsed time.
- Add tests and document how to build and run the project.

## 6. Out of scope for Week 1
SIMD acceleration, native C library integration, Disruptor integration, production market feeds, and a graphical user interface are not implemented in this milestone.
