# Week 1 Requirements

## Functional requirements
1. The application shall allocate native memory using the Foreign Function & Memory API.
2. The application shall report the requested allocation size and actual `MemorySegment` size.
3. The application shall write and read sample floating-point values from the segment.
4. The application shall close the `Arena` using a try-with-resources block.
5. The application shall estimate a European call option price using a scalar Monte Carlo simulation.
6. The application shall display the simulation path count, estimated price, and elapsed time.
7. The application shall allow memory size and simulation path count to be configured from command-line arguments.

## Non-functional requirements
- Use JDK 25.
- Use Maven for build and dependency management.
- Keep the code separated into memory and pricing packages.
- Validate user-supplied command-line values.
- Include automated tests.
- Do not claim performance improvements without measured comparison data.

## Acceptance criteria
- `mvn clean test` completes successfully on JDK 25.
- `mvn exec:java` runs the default demonstration.
- The memory demo writes and reads known float values.
- The scalar Monte Carlo result is finite and non-negative for valid example inputs.
- The program reports elapsed time and path count.
- The 2 GiB memory attempt is documented as an optional machine-dependent test.
