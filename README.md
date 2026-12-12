<<<<<<< HEAD
# PanamaMatrix
## Off-Heap Quantitative Pricing Engine

PanamaMatrix is a Java quantitative-pricing project focused on exploring off-heap memory management and high-performance numerical computation.

### Week 1 scope
This first milestone implements:

1. **Off-heap memory demonstration** using Java's Foreign Function & Memory (FFM) API (`Arena`, `MemorySegment`, and `ValueLayout`).
2. **Scalar Monte Carlo baseline** for estimating a European call option price.
3. **Basic performance measurements** for the scalar simulation.
4. **Automated tests** for the financial calculation and memory demonstration.

The scalar implementation is the baseline that the team can compare with the Vector API implementation in Week 2.

### Requirements
- JDK 25
- Apache Maven 3.9+
- VS Code with Extension Pack for Java, or another Java IDE

Check your environment:

```bash
java -version
javac -version
mvn -version
```

The Java compiler and runtime must both use JDK 25.

### Build and test

```bash
mvn clean test
```

### Run the Week 1 demonstration

```bash
mvn exec:java
```

By default, the memory demonstration allocates a small 1 MiB native-memory segment. This is intentional for a safe first run.

### Run a larger memory allocation

```bash
mvn exec:java -Dexec.args="--size-mb=100"
```

To attempt the 2 GiB allocation described in the internship brief:

```bash
mvn exec:java -Dexec.args="--size-mb=2048"
```

**Important:** Only attempt 2048 MiB when the computer has sufficient available physical/virtual memory. The operating system or JVM may reject a large allocation. The program writes sample float values at the beginning and end of the allocated segment; it does not fill all 2 GiB with data.

### Run a larger Monte Carlo simulation

```bash
mvn exec:java -Dexec.args="--paths=1000000"
```

### Example combined run

```bash
mvn exec:java -Dexec.args="--size-mb=100 --paths=1000000"
```

### What the program demonstrates
- Native memory is allocated outside the Java heap.
- `MemorySegment` provides bounded access to that memory.
- Closing the `Arena` ends the lifetime of its associated allocation.
- A scalar Monte Carlo simulation produces a baseline price and timing result.

### Week 1 folder map

```text
PanamaMatrix/
├── docs/
├── src/
│   ├── main/java/com/panamamatrix/
│   └── test/java/com/panamamatrix/
├── reports/
├── pom.xml
├── .gitignore
└── README.md
```

### Team workflow
- Work on individual feature branches.
- Commit small, meaningful changes.
- Open Pull Requests into `main`.
- Require another team member to review before merging.
- Do not commit generated `target/` build files.

### Project status
Week 1 foundation. Vector API acceleration, C interop, advanced financial Greeks, market-data ingestion, and production-scale load testing are later milestones.
=======
# Aero_Thread
Enterprise Java payment gateway using Java 25 Virtual Threads
>>>>>>> origin/main
