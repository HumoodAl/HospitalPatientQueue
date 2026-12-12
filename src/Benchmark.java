import java.util.Random;


public class Benchmark {

    static final int[] SIZES = {100000, 200000, 400000, 800000, 1600000};
    static final int TRIALS = 5;

    public static void main(String[] args) {
        System.out.println("Java version: " + System.getProperty("java.version"));


        for (int i = 0; i < 10; i++) {
            measureEnqueue(50000, true);
            measureEnqueue(50000, false);
            measureDequeue(50000, true);
            measureDequeue(50000, false);
        }

        System.out.println();
        System.out.println("Table 2. enqueue time (ms)");
        for (int n : SIZES) {
            printRow("A (Array Queue) ", n, measureEnqueue(n, true));
            printRow("B (Linked Queue)", n, measureEnqueue(n, false));
        }

        System.out.println();
        System.out.println("Table 3. dequeue time (ms)");
        for (int n : SIZES) {
            printRow("A (Array Queue) ", n, measureDequeue(n, true));
            printRow("B (Linked Queue)", n, measureDequeue(n, false));
        }
    }

    /** Creates a new empty queue: the array queue or the linked queue. */
    static WaitingList newQueue(boolean useArray) {
        if (useArray) {
            return new ArrayPatientQueue();
        } else {
            return new LinkedPatientQueue();
        }
    }

    /** Creates n patients with random ages. The same seed always gives the same patients. */
    static Patient[] makePatients(int n, int seed) {
        Random random = new Random(seed);
        Patient[] patients = new Patient[n];
        for (int i = 0; i < n; i++) {
            patients[i] = new Patient(i, "Patient" + i, random.nextInt(131));
        }
        return patients;
    }

    /** Returns the time (ms) to add n patients, for each of the 5 trials. */
    static double[] measureEnqueue(int n, boolean useArray) {
        double[] times = new double[TRIALS];
        for (int t = 0; t < TRIALS; t++) {
            Patient[] patients = makePatients(n, t); // not timed
            WaitingList queue = newQueue(useArray);
            System.gc();                             // clean memory before timing

            long start = System.nanoTime();
            for (int i = 0; i < n; i++) {
                queue.enqueue(patients[i]);
            }
            long end = System.nanoTime();

            times[t] = (end - start) / 1000000.0; // nanoseconds -> milliseconds
        }
        return times;
    }

    /** Returns the time (ms) to remove all n patients, for each of the 5 trials. */
    static double[] measureDequeue(int n, boolean useArray) {
        double[] times = new double[TRIALS];
        for (int t = 0; t < TRIALS; t++) {
            Patient[] patients = makePatients(n, t);
            WaitingList queue = newQueue(useArray);
            for (int i = 0; i < n; i++) {           // fill the queue first (not timed)
                queue.enqueue(patients[i]);
            }
            System.gc();

            long start = System.nanoTime();
            while (!queue.isEmpty()) {
                queue.dequeue();
            }
            long end = System.nanoTime();

            times[t] = (end - start) / 1000000.0;
        }
        return times;
    }

    /** Prints one table row: method, n, the 5 trials, and their mean. */
    static void printRow(String method, int n, double[] times) {
        double sum = 0;
        System.out.printf("%s  n=%-8d", method, n);
        for (double time : times) {
            System.out.printf("%9.3f", time);
            sum += time;
        }
        System.out.printf("   mean = %.3f%n", sum / times.length);
    }
}