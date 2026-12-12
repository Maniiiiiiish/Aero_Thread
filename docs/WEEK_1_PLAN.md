# Week 1 Development Plan

## Goal
Create the project foundation, demonstrate off-heap allocation, and establish a scalar Monte Carlo pricing baseline.

## Work breakdown
### Task 1 – Project setup
- Install and select JDK 25.
- Install Maven.
- Create the Maven project.
- Verify `mvn clean test`.

### Task 2 – Off-heap memory
- Create `OffHeapMemoryDemo`.
- Allocate native memory through `Arena`.
- Access the memory using `MemorySegment` and `ValueLayout.JAVA_FLOAT`.
- Write and read sample values.
- Close the arena deterministically.

### Task 3 – Scalar pricing baseline
- Create `MonteCarloPricer`.
- Simulate terminal stock prices using geometric Brownian motion.
- Calculate European call payoffs.
- Discount the average payoff to the present.
- Use a fixed random seed for repeatable test results.

### Task 4 – Run and document
- Run tests.
- Run the default demonstration.
- Run a larger path-count experiment.
- Optionally attempt 2048 MiB native allocation if the machine can support it.
- Record actual results in `reports/WEEK_1_RESULTS.md`.

## Suggested four-person ownership
- Member 1 / Project lead: repository setup, integration, review, documentation.
- Member 2: off-heap memory demo and memory tests.
- Member 3: scalar Monte Carlo pricing and financial correctness tests.
- Member 4: run measurements, verify output, and maintain the results report.

All members should review the shared interfaces and contribute commits or reviews. Ownership is a suggested split and should be agreed by the team.

## Definition of done
The Week 1 milestone is complete when the application builds, tests pass, memory allocation/read/write is demonstrated, scalar pricing runs, and measured results are documented without inventing benchmark claims.
