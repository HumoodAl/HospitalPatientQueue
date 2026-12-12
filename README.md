# Hospital Patient Waiting Line (CCS 270 Project)

A hospital waiting line is a Queue (FIFO: first come, first served).
This project implements it in two ways and compares them:

- **A: Array Queue**: circular array; enqueue O(1) amortized, dequeue O(1)
- **B: Linked List Queue**: singly linked list with head and tail; enqueue O(1), dequeue O(1)

## Files
| File | Purpose |
|---|---|
| `src/Patient.java` | Patient data and input validation |
| `src/WaitingList.java` | Shared Queue interface |
| `src/ArrayPatientQueue.java` | Alternative A |
| `src/LinkedPatientQueue.java` | Alternative B |
| `src/HospitalSystem.java` | Interactive menu for the live demo |
| `src/Benchmark.java` | Timing of enqueue and dequeue (5 trials per size) |

## How to run
```bash
javac -d out src/*.java
java -cp out HospitalSystem   # live demo
java -cp out Benchmark        # timing experiments
```
